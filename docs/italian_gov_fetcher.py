# WORK IN PROGRESS
# Brace! Brace! Ugly and unifished code below
# This script downloads and parses financial information from italian cities

import os
from random import randint
from time import sleep
import requests
from bs4 import BeautifulSoup

URL = "https://finanzalocale.interno.gov.it/apps/floc.php/indicatori/index/codice_ente/{city_code}/anno/{year}/cod/8/md/0/tipo_certificato/C/tipo_ente/CO"
HTTP_HEADERS = {
    'user-agent': 'Mozilla/5.0 (platform; rv:geckoversion) Gecko/geckotrail Firefox/firefoxversion'}

entities = [
['1030260620','OLMENETA','CO'],
['1030150080','BAGOLINO','CO'],
['4170640580','PICERNO','CO'],
['2050900560','MARANO VICENTINO','CO'],
['2080290010','ARGENTA','CO'],
['4160410600','POGGIARDO','CO'],
['2080660100','FAENZA','CO'],
['2060851170','TARVISIO','CO'],
['4180250150','BELVEDERE MARITTIMO','CO'],
['4180670701','SAN FERDINANDO','CO'],
['1030151740','TEMU','CO'],
['2050900120','BASSANO DEL GRAPPA','CO'],
['2080680370','SAN MARTINO IN RIO','CO'],
['2060930250','MANIAGO','CO'],
['1030150880','LOZIO','CO'],
['2080680260','LUZZARA','CO'],
['2050870420','VENEZIA','CO'],
['4150200670','RECALE','CO'],
['1030450270','GONZAGA','CO'],
['2080680320','REGGIOLO','CO'],
['4130600280','PESCARA','CO'],
['2080500380','SAN PROSPERO','CO'],
['4160410260','DISO','CO'],
['4130790270','MONTORIO AL VOMANO','CO'],
['3120700500','LANUVIO','CO'],
['1030150960','MANERBIO','CO'],
['3090630140','PISTOIA','CO'],
['4160310500','SANTAGATA DI PUGLIA','CO'],
['1030490270','BOLLATE','CO'],
['4150200220','CASERTA','CO'],
['4180250400','CETRARO','CO'],
['3110030210','JESI','CO'],
['3120701100','VELLETRI','CO'],
['2050840820','SUSEGANA','CO'],
['2080660070','CERVIA','CO'],
['4130790001','ALBA ADRIATICA','CO'],
['2060920060','TRIESTE','CO'],
['2050900550','MALO','CO'],
['2080560140','FIDENZA','CO'],
['1030150610','DELLO','CO'],
['3100800230','ORVIETO','CO'],
['1030151900','VILLA CARCINA','CO'],
['3090420060','CASTAGNETO CARDUCCI','CO'],
['1030121540','PIANICO','CO'],
['4170640680','ROCCANOVA','CO'],
['1010810760','CHIERI','CO'],
['1030240620','CERNOBBIO','CO'],
['4160410050','ANDRANO','CO'],
['2050840900','VILLORBA','CO'],
['1030120900','ENDINE GAIANO','CO'],
['1030151180','OSPITALETTO','CO'],
['4150721370','SCAFATI','CO'],
['1030150890','LUMEZZANE','CO'],
['1030151800','TRENZANO','CO'],
['1030151570','ROVATO','CO'],
['4160090460','TURI','CO'],
['1030120210','BARZANA','CO'],
['4150080380','GROTTAMINARDA','CO'],
['1030490090','ARESE','CO'],
['4130380490','LAQUILA','CO'],
['4180251321','SANTA MARIA DEL CEDRO','CO'],
['3100580390','PERUGIA','CO'],
['1030450390','PEGOGNAGA','CO'],
['1030150420','CAZZAGO SAN MARTINO','CO'],
['4150510570','POMIGLIANO DARCO','CO'],
['2081010130','RICCIONE','CO'],
['3090300330','PONTASSIEVE','CO'],
['3120700850','ROCCA DI PAPA','CO'],
['2080610320','PIACENZA','CO'],
['3090460030','CARRARA','CO'],
['3120400320','TERRACINA','CO'],
['1030260250','CASTELVERDE','CO'],
['1011020500','OMEGNA','CO'],
['5200170090','CAGLIARI','CO'],
['4180250820','MONTALTO UFFUGO','CO'],
['2050900610','MONTECCHIO MAGGIORE','CO'],
['3110060180','FALERONE','CO'],
['4180670930','TAURIANOVA','CO'],
['4160310020','ALBERONA','CO'],
['1030260720','PIEVE DOLMI','CO'],
['2050840210','CONEGLIANO','CO'],
['1030150210','BOVEGNO','CO'],
['2080320430','SARSINA','CO'],
['2050840020','ARCADE','CO'],
['2081010140','RIMINI','CO'],
['5200530920','TORTOLI','CO'],
['4160410840','TAVIANO','CO'],
['3110030020','ANCONA','CO'],
['2050901150','VELO DASTICO','CO'],
['2080500270','NONANTOLA','CO'],
['1030260750','POZZAGLIO ED UNITI','CO'],
['4160310290','MARGHERITA DI SAVOIA','CO'],
['2050540600','PADOVA','CO'],
['3120700371','FIUMICINO','CO'],
['1070390150','LA SPEZIA','CO'],
['4150721160','SALERNO','CO'],
['2060350110','MONFALCONE','CO'],
['3110590420','PENNABILLI','CO'],
['4180250460','COSENZA','CO'],
['4180220280','CHIARAVALLE CENTRALE','CO'],
['1030150120','BERLINGO','CO'],
['1030150390','CASTENEDOLO','CO'],
['4160310400','ROCCHETTA SANTANTONIO','CO'],
['1030150490','CIMBERGO','CO'],
['1070740560','SAVONA','CO'],
['2080320110','FORLI','CO'],
['4160410150','CASARANO','CO'],
['4150510350','GRAGNANO','CO'],
['1030121890','SERIATE','CO'],
['2050840560','PIEVE DI SOLIGO','CO'],
['2080680160','CASTELNOVO NE MONTI','CO'],
['2080500440','SPILAMBERTO','CO'],
['2080680430','VEZZANO SUL CROSTOLO','CO'],
['2080660140','RAVENNA','CO'],
['1010810240','BEINASCO','CO'],
['3100800061','AVIGLIANO','CO'],
['4160310050','ASCOLI SATRIANO','CO'],
['2050900880','ROSSANO','CO'],
#N/A
['1030120240','BERGAMO','CO'],
['3110030310','MORRO DALBA','CO'],
['2080500130','FIORANO MODENESE','CO'],
['1070370520','SANREMO','CO'],
['4130380320','CELANO','CO'],
['1030151400','PONTEVICO','CO'],
['1010520230','BORGOMANERO','CO'],
['3100580270','MARSCIANO','CO'],
['4160090290','MOLFETTA','CO'],
['1030150240','BRAONE','CO'],
['4170640940','VENOSA','CO'],
['2050900870','ROSA','CO'],
['2080680330','REGGIO NELLEMILIA','CO'],
['3120700320','CIVITAVECCHIA','CO'],
['1030241780','PORLEZZA','CO'],
['4160410860','TREPUZZI','CO'],
['3120910460','SAN LORENZO NUOVO','CO'],
['4160310510','SERRACAPRIOLA','CO'],
['4160410910','VEGLIE','CO'],
['3090300160','FIGLINE VALDARNO','CO'],
['3090300190','FUCECCHIO','CO'],
['1030151260','PASPARDO','CO'],
['1030151830','VALLIO TERME','CO'],
['2080680130','CASINA','CO'],
['2080500080','CASTELVETRO DI MODENA','CO'],
['4150720870','PADULA','CO'],
['3120700491','LADISPOLI','CO'],
['4170640470','MELFI','CO'],
['2050840860','VALDOBBIADENE','CO'],
['3090300150','FIESOLE','CO'],
['1030151350','POLAVENO','CO'],
['4150720180','BUONABITACOLO','CO'],
['3120910010','ACQUAPENDENTE','CO'],
['2081010050','MISANO ADRIATICO','CO'],
['4150510010','ACERRA','CO'],
['2080290100','JOLANDA DI SAVOIA','CO'],
['2060930350','PRAVISDOMINI','CO'],
['4130230150','CASALBORDINO','CO'],
['2080680110','CARPINETI','CO'],
['4150200150','CAPUA','CO'],
['1030450490','REVERE','CO'],
['4170640830','SAVOIA DI LUCANIA','CO'],
['2080560180','LANGHIRANO','CO'],
['2050870360','SANTO STINO DI LIVENZA','CO'],
['4150080050','ARIANO IRPINO','CO'],
['2050901110','VALDAGNO','CO'],
['1010812110','RIVOLI','CO'],
['4160410290','GALATONE','CO'],
['1030150062','AZZANO MELLA','CO'],
['2080680390','SANTILARIO DENZA','CO'],
['3120910470','SORIANO NEL CIMINO','CO'],
['2060930290','PASIANO DI PORDENONE','CO'],
['1030240720','COMO','CO'],
['1030150280','CALCINATO','CO'],
['5190480560','MONTALBANO ELICONA','CO'],
['2080130300','GRANAROLO DELLEMILIA','CO'],
['3120700900','ROMA','CO'],
['1030150530','COLLIO','CO'],
['1030151820','URAGO DOGLIO','CO'],
['1070740120','BORGHETTO SANTO SPIRITO','CO'],
['2080560270','PARMA','CO'],
['2080680400','SCANDIANO','CO'],
['3110440440','RECANATI','CO'],
['2080500390','SASSUOLO','CO'],
['3110060680','SERVIGLIANO','CO'],
['3120700390','FRASCATI','CO'],
['1030860190','BUSTO ARSIZIO','CO'],
['1030491480','MONZA','CO'],
['1030240420','CAPIAGO INTIMIANO','CO'],
['3090620260','POMARANCE','CO'],
['1030150510','COCCAGLIO','CO'],
['4130380460','GIOIA DEI MARSI','CO'],
['5190210150','CATANIA','CO'],
['3090620140','FAUGLIA','CO'],
['2080500420','SESTOLA','CO'],
['1030120980','FONTENO','CO'],
['1030450350','MOGLIA','CO'],
['3090750320','SIENA','CO'],
['1030990100','CASALPUSTERLENGO','CO'],
['1030450370','MOTTEGGIANA','CO'],
['1030150950','MANERBA DEL GARDA','CO'],
['3120701030','TIVOLI','CO'],
['1030150680','GARDONE RIVIERA','CO'],
['4150200480','MADDALONI','CO'],
['1030450140','CASTEL DARIO','CO'],
['1070340560','SANTO STEFANO DAVETO','CO'],
['1030150730','GIANICO','CO'],
['4150510620','QUALIANO','CO'],
['2050901080','TORRI DI QUARTESOLO','CO'],
['2050840870','VAZZOLA','CO'],
['1030490850','CORBETTA','CO'],
['1010070050','ASTI','CO'],
['4150200120','CANCELLO ED ARNONE','CO'],
['2050710120','CASTELMASSA','CO'],
['4150110470','PAOLISI','CO'],
['3090300170','FIRENZE','CO'],
['1030120880','DALMINE','CO'],
['4160410720','SCORRANO','CO'],
['2050870230','MIRA','CO'],
['1030980420','LECCO','CO'],
['2050890950','VILLAFRANCA DI VERONA','CO'],
['2050900380','DUEVILLE','CO'],
['4130790240','GIULIANOVA','CO'],
['2050901050','THIENE','CO'],
['1070340250','GENOVA','CO'],
['4150200990','VILLA LITERNO','CO'],
['1010811180','GRUGLIASCO','CO'],
['4150110010','AIROLA','CO'],
['4150720730','MONTECORVINO ROVELLA','CO'],
['4150200680','RIARDO','CO'],
['1030450300','MANTOVA','CO'],
['4150510490','NAPOLI','CO'],
['1030450520','RONCOFERRARO','CO'],
['2080500450','VIGNOLA','CO'],
['1030150930','MALEGNO','CO'],
['3110060650','SAN BENEDETTO DEL TRONTO','CO'],
['2060851290','UDINE','CO'],
['1030450240','GAZOLDO DEGLI IPPOLITI','CO'],
['2080560370','SORBOLO','CO'],
['1030151780','TRAVAGLIATO','CO'],
['2080500360','SAN FELICE SUL PANARO','CO'],
['4130790100','CASTELLALTO','CO'],
['4160410780','SQUINZANO','CO'],
['1070370610','VENTIMIGLIA','CO'],
['4160090370','RUVO DI PUGLIA','CO'],
['3120330330','FERENTINO','CO'],
['1070740010','ALASSIO','CO'],
['3090620250','PISA','CO'],
['1010521420','TRECATE','CO'],
['4150200100','CALVI RISORTA','CO'],
['4160310560','TROIA','CO'],
['4130230220','CHIETI','CO'],
['1070740340','LOANO','CO'],
['1030980130','CALOLZIOCORTE','CO'],
['2050900570','MAROSTICA','CO'],
['1030491290','MAGENTA','CO'],
['3110590280','MONDAVIO','CO'],
['4160090130','CANOSA DI PUGLIA','CO'],
['2080680200','CORREGGIO','CO'],
['3120700230','CASTEL MADAMA','CO'],
['1030450050','BORGOFORTE','CO'],
['2080560390','TIZZANO VAL PARMA','CO'],
['1030150460','CETO','CO'],
['2080500370','SAN POSSIDONIO','CO'],
['4130230990','VASTO','CO'],
['2080500050','CARPI','CO'],
['2050900470','GRUMOLO DELLE ABBADESSE','CO'],
['1030860130','BODIO LOMNAGO','CO'],
['4150510610','PROCIDA','CO'],
['2080680030','BAISO','CO'],
['1030120830','COSTA VOLPINO','CO'],
['3120330190','CASSINO','CO'],
['4130600120','CITTA SANTANGELO','CO'],
['2080680290','POVIGLIO','CO'],
['4130600300','PIANELLA','CO'],
['4150080080','AVELLINO','CO'],
['1010960040','BIELLA','CO'],
['1030151470','PROVAGLIO DISEO','CO'],
['3100800320','TERNI','CO'],
['1030151580','RUDIANO','CO'],
['2050840120','CASTELFRANCO VENETO','CO'],
['1030450130','CASTELBELFORTE','CO'],
['2080500240','MONTECRETO','CO'],
['4160310070','BOVINO','CO'],
['1030450020','ASOLA','CO'],
['3090420180','SAN VINCENZO','CO'],
['4150510830','TORRE ANNUNZIATA','CO'],
['4150510280','CIMITILE','CO'],
['2080130240','CREVALCORE','CO'],
['2080560420','TRAVERSETOLO','CO'],
['4160780070','GINOSA','CO'],
['4160410420','MELENDUGNO','CO'],
['4170640650','RIONERO IN VULTURE','CO'],
['2080680230','GUALTIERI','CO'],
['4160160180','TORCHIAROLO','CO'],
['1070340660','VOBBIA','CO'],
['2080500150','FORMIGINE','CO'],
['4170640610','PIGNOLA','CO'],
['2050840670','RIESE PIO X','CO'],
['4150720060','AMALFI','CO'],
['4150720140','BATTIPAGLIA','CO'],
['4160090260','MINERVINO MURGE','CO'],
['3110060190','FERMO','CO'],
['1030490030','AGRATE BRIANZA','CO'],
['4160090390','SANNICANDRO DI BARI','CO'],
['2080130460','OZZANO DELLEMILIA','CO'],
['2050900970','SARCEDO','CO'],
['2050901040','TEZZE SUL BRENTA','CO'],
['4160160100','MESAGNE','CO'],
['1030490810','COLOGNO MONZESE','CO'],
['2080680380','SAN POLO DENZA','CO'],
['1030450160','CASTELLUCCHIO','CO'],
['1030450210','CURTATONE','CO'],
['2080680280','NOVELLARA','CO'],
['2081010010','BELLARIA-IGEA MARINA','CO'],
['4160090420','TERLIZZI','CO'],
['3100580510','SPOLETO','CO'],
['2080130060','BOLOGNA','CO'],
['1010272220','SOMMARIVA DEL BOSCO','CO'],
['3110060601','PORTO SANTELPIDIO','CO'],
['1030491780','PREGNANA MILANESE','CO'],
['1030121950','SOVERE','CO'],
['3120910580','VITERBO','CO'],
['2050900300','CHIUPPANO','CO'],
['4180220641','LAMEZIA TERME','CO'],
['3090300140','EMPOLI','CO'],
['1030260300','CINGIA DEBOTTI','CO'],
['1030450170','CASTIGLIONE DELLE STIVIERE','CO'],
['2050870190','IESOLO','CO'],
['2050840450','MONTEBELLUNA','CO'],
['1030151950','VOBARNO','CO'],
['2050710040','BADIA POLESINE','CO'],
['4160410360','LEVERANO','CO'],
['2080560230','MONTECHIARUGOLO','CO'],
['1030151650','SAREZZO','CO'],
['3120700630','MONTE PORZIO CATONE','CO'],
['2080500040','CAMPOSANTO','CO'],
['3110030130','CERRETO DESI','CO'],
['1030120320','BOSSICO','CO'],
['4150510240','CASTELLAMMARE DI STABIA','CO'],
['4150721480','TORRACA','CO'],
['4180670120','BOVALINO','CO'],
['1010812620','TORINO','CO'],
['3120330550','POFI','CO'],
['1030450480','REDONDESCO','CO'],
['3091000050','PRATO','CO'],
['4160160080','FRANCAVILLA FONTANA','CO'],
['1030150470','CHIARI','CO'],
['2050900910','SANDRIGO','CO'],
['4181030370','SERRA SAN BRUNO','CO'],
['2080500120','FINALE EMILIA','CO'],
['4160090350','PUTIGNANO','CO'],
['2080130530','SAN GIOVANNI IN PERSICETO','CO'],
['5190480470','MESSINA','CO'],
['3110030300','MONTE SAN VITO','CO'],
['4160310210','DELICETO','CO'],
['2050890440','LEGNAGO','CO'],
['1030150061','ARTOGNE','CO'],
['2080560090','COLLECCHIO','CO'],
['2080660120','LUGO','CO'],
['4160410181','CASTRO','CO'],
['4130380610','OPI','CO'],
['2080130540','SAN LAZZARO DI SAVENA','CO'],
['2050900250','CARTIGLIANO','CO'],
['1030150400','CASTO','CO'],
['4130790080','CANZANO','CO'],
['1030450450','PORTO MANTOVANO','CO'],
['1030150650','ESINE','CO'],
['4150720900','PELLEZZANO','CO'],
['4130380680','PESCASSEROLI','CO'],
['4160090110','BITONTO','CO'],
['1030491450','MILANO','CO'],
['2080130320','IMOLA','CO'],
['2050840740','SANTA LUCIA DI PIAVE','CO'],
['2050870330','SAN DONA DI PIAVE','CO'],
['2050900350','COSTABISSARA','CO'],
['2080500290','PAVULLO NEL FRIGNANO','CO'],
['2050890580','PESCHIERA DEL GARDA','CO'],
['4150720250','CAPACCIO','CO'],
['5200730620','SASSARI','CO'],
['4160310450','SAN MARCO IN LAMIS','CO'],
['4150200170','CARINOLA','CO'],
['4180670380','GIOIA TAURO','CO'],
['2050870370','SCORZE','CO'],
['1030491070','GORGONZOLA','CO'],
['2080500220','MIRANDOLA','CO'],
['4150510140','CAPRI','CO'],
['2081010020','CATTOLICA','CO'],
['2080680040','BIBBIANO','CO'],
['4160780030','CASTELLANETA','CO'],
['1030150440','CELLATICA','CO'],
['5200730680','TEMPIO PAUSANIA','CO'],
['4150721400','SERRE','CO'],
['4160310230','FOGGIA','CO'],
['4170640280','CHIAROMONTE','CO'],
['3120400190','PRIVERNO','CO'],
['1030151600','SALE MARASINO','CO'],
['4130790360','ROSETO DEGLI ABRUZZI','CO'],
['3090300240','LASTRA A SIGNA','CO'],
['1030121730','ROMANO DI LOMBARDIA','CO'],
['3100800220','NARNI','CO'],
['3090050330','SAN GIOVANNI VALDARNO','CO'],
['3090300380','SAN CASCIANO IN VAL DI PESA','CO'],
['4160410470','MONTERONI DI LECCE','CO'],
['2080290070','COPPARO','CO'],
['4160310550','TRINITAPOLI','CO'],
['2080320060','CESENA','CO'],
['2080680450','VILLA MINOZZO','CO'],
['3120700780','POMEZIA','CO'],
['2080130020','ARGELATO','CO'],
['1030151390','PONTE DI LEGNO','CO'],
['1030150971','MARMENTINO','CO'],
['4180670430','LOCRI','CO'],
['3090620080','CASCINA','CO'],
['2050900080','ARZIGNANO','CO'],
['4160310520','STORNARA','CO'],
['1030241370','MARIANO COMENSE','CO'],
['2080500430','SOLIERA','CO'],
['2080560200','MEDESANO','CO'],
['4150720830','OLIVETO CITRA','CO'],
['1030150550','COMEZZANO CIZZAGO','CO'],
['1030151080','NAVE','CO'],
['1030260340','CREMA','CO'],
['4160410300','GALLIPOLI','CO'],
['2080500210','MEDOLLA','CO'],
['1030450010','ACQUANEGRA SUL CHIESE','CO'],
['4160410930','ZOLLINO','CO'],
['4130790400','TERAMO','CO'],
['2050710410','ROVIGO','CO'],
['1030151550','ROE VOLCIANO','CO'],
['4150721320','SAN VALENTINO TORIO','CO'],
['4160160170','SAN VITO DEI NORMANNI','CO'],
['3110060410','MONTEGRANARO','CO'],
['3120700460','GROTTAFERRATA','CO'],
['4160410100','CAMPI SALENTINA','CO'],
['1030120370','BREMBATE DI SOPRA','CO'],
['2080680270','MONTECCHIO EMILIA','CO'],
['1030150010','ACQUAFREDDA','CO'],
['2050900810','POVE DEL GRAPPA','CO'],
['1030151880','VESTONE','CO'],
['4160410240','CURSI','CO'],
['2050890930','VIGASIO','CO'],
['2080680060','BRESCELLO','CO'],
['2080290080','FERRARA','CO'],
['4160090340','POLIGNANO A MARE','CO'],
['4180670860','SEMINARA','CO'],
['1030120070','ALMENNO SAN BARTOLOMEO','CO'],
['2050540860','SELVAZZANO DENTRO','CO'],
['1030151110','NUVOLERA','CO'],
['1030260320','CORTE DEFRATI','CO'],
['4150200360','FRANCOLISE','CO'],
['1030260410','DRIZZONA','CO'],
['2080500030','CAMPOGALLIANO','CO'],
['4150510210','CASAVATORE','CO'],
['2050890900','VERONA','CO'],
['3090420040','CAPOLIVERI','CO'],
['1030150850','LONATO','CO'],
['4160410090','CALIMERA','CO'],
['1070740490','PIETRA LIGURE','CO'],
['2050840530','PADERNO DEL GRAPPA','CO'],
['2080610400','SAN GIORGIO PIACENTINO','CO'],
['4160090380','SAMMICHELE DI BARI','CO'],
['1030770450','MORBEGNO','CO'],
['2050900980','SAREGO','CO'],
['4150720550','GIFFONI SEI CASALI','CO'],
['4160310090','CANDELA','CO'],
['4140190060','CAMPOBASSO','CO'],
['2080290150','OSTELLATO','CO'],
['2050840470','MORIAGO DELLA BATTAGLIA','CO'],
['4170640120','BELLA','CO'],
['4160310330','ORSARA DI PUGLIA','CO'],
['2080680100','CAMPEGINE','CO'],
['1030260490','GRONTARDO','CO'],
['1030151890','VEZZA DOGLIO','CO'],
['4160410490','MORCIANO DI LEUCA','CO'],
['1010020030','ALESSANDRIA','CO'],
['4180670880','SIDERNO','CO'],
['1030150690','GARDONE VAL TROMPIA','CO'],
['2080290060','COMACCHIO','CO'],
['3090430330','VIAREGGIO','CO'],
['2080680020','BAGNOLO IN PIANO','CO'],
['1030450570','SAN GIORGIO DI MANTOVA','CO'],
['2080500190','MARANELLO','CO'],
['4160780270','TARANTO','CO'],
['2080500090','CAVEZZO','CO'],
['1030450700','VOLTA MANTOVANA','CO'],
['2050840080','CARBONERA','CO'],
['2080680010','ALBINEA','CO'],
['4150510800','SORRENTO','CO'],
['1030151430','PRALBOINO','CO'],
['4150720670','MERCATO SAN SEVERINO','CO'],
['1030260700','PIADENA','CO'],
['2080680300','QUATTRO CASTELLA','CO'],
['1030122100','TREVIGLIO','CO'],
['5200170510','QUARTU SANTELENA','CO'],
['4170640520','MURO LUCANO','CO'],
['2080680340','RIO SALICETO','CO'],
['4160410890','UGENTO','CO'],
['3090300220','IMPRUNETA','CO'],
['2080500230','MODENA','CO'],
['5190550510','PALERMO','CO'],
['4150510370','ISCHIA','CO'],
['1030490550','CASARILE','CO'],
['1030491410','MELZO','CO'],
['3090360100','GROSSETO','CO'],
['4160160060','ERCHIE','CO'],
['4130790010','ANCARANO','CO'],
['2080500200','MARANO SUL PANARO','CO'],
['2050840490','NERVESA DELLA BATTAGLIA','CO'],
['2080130080','BUDRIO','CO'],
['3120700291','CIAMPINO','CO'],
['4160410340','LECCE','CO'],
['4130790290','MOSCIANO SANTANGELO','CO'],
['1030490750','CESANO MADERNO','CO'],
['4150510060','BACOLI','CO'],
['2080320070','CESENATICO','CO'],
['3090300410','SCANDICCI','CO'],
['4180250330','CASTROVILLARI','CO'],
['4180670850','SCILLA','CO'],
['1030450340','MEDOLE','CO'],
['1030492080','SESTO SAN GIOVANNI','CO'],
['5190210110','CALTAGIRONE','CO'],
['3110440430','POTENZA','CO'],
['1030492370','VILLASANTA','CO'],
['2080680240','GUASTALLA','CO'],
['2050870290','PORTOGRUARO','CO'],
['4150200580','PIETRAMELARA','CO'],
['2080500280','NOVI DI MODENA','CO'],
['2050840180','CISON DI VALMARINO','CO'],
['3090460100','MASSA','CO'],
['4150510170','CASALNUOVO DI NAPOLI','CO'],
['1030150970','MARCHENO','CO'],
['1030122300','VILLONGO','CO'],
['1030450280','GUIDIZZOLO','CO'],
['1030150710','GAVARDO','CO'],
['4150200830','SANTA MARIA CAPUA VETERE','CO'],
['1030120040','ALBINO','CO'],
['2040830000','TRENTO','AP'],
['2050840000','TREVISO','AP'],
['5190760000','SIRACUSA','AP'],
['2050540000','PADOVA','AP'],
['2050900000','VICENZA','AP'],
['1030450000','MANTOVA','AP'],
['4130790000','TERAMO','AP'],
['2080320000','FORLI - CESENA','AP'],
['1070340000','GENOVA','AP'],
['2080560000','PARMA','AP'],
['2050870000','VENEZIA','AP'],
['3120330000','FROSINONE','AP'],
['1030150000','BRESCIA','AP'],
['3090430000','LUCCA','AP'],
['3100580000','PERUGIA','AP'],
['3090050000','AREZZO','AP'],
['2050100000','BELLUNO','AP'],
['4130230000','CHIETI','AP'],
['3090460000','MASSA CARRARA','AP'],
['4160780000','TARANTO','AP'],
['3090620000','PISA','AP'],
['4170640000','POTENZA','AP'],
['1030490000','MILANO','AP'],
['1030240000','COMO','AP'],
['3110590000','PESARO E URBINO','AP'],
['5190550000','PALERMO','AP'],
['2081010000','RIMINI','AP'],
['3091000000','PRATO','AP'],
['4130600000','PESCARA','AP'],
['1030980000','LECCO','AP'],
['2080680000','REGGIO NELLEMILIA','AP'],
['4180250000','COSENZA','AP'],
['4150720000','SALERNO','AP'],
['1070370000','IMPERIA','AP'],
['1070740000','SAVONA','AP'],
['3110060000','ASCOLI PICENO','AP'],
['1010020000','ALESSANDRIA','AP'],
['3110440000','MACERATA','AP'],
['2050890000','VERONA','AP'],
['1010960000','BIELLA','AP'],
['2050710000','ROVIGO','AP'],
['2060850000','UDINE','AP'],
['1010810000','TORINO','AP'],
['4160410000','LECCE','AP'],
['3120700000','ROMA','AP'],
['3110030000','ANCONA','AP'],
['2080130000','BOLOGNA','AP'],
['4180970000','CROTONE','AP'],
['4181030000','VIBO VALENTIA','AP'],
['2080660000','RAVENNA','AP']
]

START_YEAR = 1998
END_YEAR = 2011

OUTPUT_FOLDER = 'output'

def fetch():

    if not os.path.exists(OUTPUT_FOLDER):
        os.mkdir(OUTPUT_FOLDER)

    for entity in entities:
        code = entity[0]
        name = entity[1]
        kind = entity[2]

        for year in range(START_YEAR, END_YEAR+1):

            file_name = f'{OUTPUT_FOLDER}/Indicatori-{kind}-{name}-{code}-{year}.html'

            if not os.path.exists(file_name):
                print(f"Downloading indicatori of {name} ({kind}) for {year}")
                url = URL.format(city_code=code, year=year)

                try:
                    response = requests.get(url, headers=HTTP_HEADERS, timeout=10)

                except Exception as e:
                    print(e)

                file = open(file_name, 'w', encoding='iso-8859-1')
                file.write(response.text)
                file.close()

                sleep(randint(1, 2))


def extract():

    files = os.listdir(OUTPUT_FOLDER)

    csv_header = "TYPE;NAME;CODE;YEAR;VALORE_ENTE;VALORE_PROVINCIA;VALORE_REGIONE;VALORE_NAZIONE"

    output_file_name = f"{OUTPUT_FOLDER}/_Indicatori-Intervento-Regionale_(mpc).csv"
    csv_file = open(output_file_name, "w", encoding='iso-8859-1')
    csv_file.write(csv_header+'\n')

    for file_name in sorted(files):

        if '.html' in file_name:
            print(f'Extracting {file_name}')
            canonical_file = f"{OUTPUT_FOLDER}/{file_name}"

            file = open(canonical_file, encoding='iso-8859-1')
            html = file.read()

            file_name_chunks = file_name.replace('.html', '').replace('Indicatori-', '').split('-')
            kind = file_name_chunks[0]
            name = file_name_chunks[1]
            code = file_name_chunks[2]
            year = file_name_chunks[3]

            csv_line = ""

            if 'Non esistono indicatori finanziari' in html:
                csv_line = f"{kind};{name};{code};{year};0.00;0.00;0.00;0.00"

            elif kind == 'CO':
                soup = BeautifulSoup(html, 'html.parser')
                table = soup.find(class_='table table-striped table-bordered table-condensed')

                try:
                    # Extract table headers
                    headers = table.contents[1]
                    column1 = headers.contents[1].text
                    column3 = headers.contents[3].text
                    column5 = headers.contents[5].text
                    column7 = headers.contents[7].text

                    valid_table_headers = (column1 == 'Valore Ente' and
                                            column3 == 'Valore Provincia' and 
                                            column5 == 'Valore Regione' and 
                                            column7 == 'Valore Nazione')

                    # Expected table headers
                    if valid_table_headers:

                        # Extract data
                        row_intervento_regionale = table.contents[5]
                        valore_ente = row_intervento_regionale.contents[1].text
                        valore_provincia =row_intervento_regionale.contents[3].text
                        valore_regione = row_intervento_regionale.contents[5].text
                        valore_nazione = row_intervento_regionale.contents[7].text

                        valore_ente = format_number(valore_ente)
                        valore_provincia = format_number(valore_provincia)
                        valore_regione = format_number(valore_regione)
                        valore_nazione = format_number(valore_nazione)

                        csv_line = f"{kind};{name};{code};{year};{valore_ente};{valore_provincia};{valore_regione};{valore_nazione}"

                    # Unexpected table headers
                    else:
                        csv_line = f"{kind};{name};{code};{year};wrong_table_header;wrong_table_header;wrong_table_header;wrong_table_header"

                except:
                    # Cannot parse table
                    csv_line = f"{kind};{name};{code};{year};parse_error;parse_error;parse_error;parse_error"
            
            elif kind == 'AP':
                soup = BeautifulSoup(html, 'html.parser')
                table = soup.find(class_='table table-striped table-bordered table-condensed')

                try:
                    # Extract table headers
                    headers = table.contents[1]
                    column1 = headers.contents[1].text
                    column3 = headers.contents[3].text
                    column5 = headers.contents[5].text

                    valid_table_headers = (column1 == 'Valore Ente' and
                                            column3 == 'Valore Regione' and 
                                            column5 == 'Valore Nazione')

                    # Expected table headers
                    if valid_table_headers:

                        # Extract data
                        row_intervento_regionale = table.contents[5]
                        valore_ente = row_intervento_regionale.contents[1].text
                        valore_regione =row_intervento_regionale.contents[3].text
                        valore_nazione = row_intervento_regionale.contents[5].text

                        valore_ente = format_number(valore_ente)
                        valore_regione = format_number(valore_regione)
                        valore_nazione = format_number(valore_nazione)
                        valore_provincia = '0.00' # hard coded

                        "TYPE;NAME;CODE;YEAR;VALORE_ENTE;VALORE_PROVINCIA;VALORE_REGIONE;VALORE_NAZIONE"
                        csv_line = f"{kind};{name};{code};{year};{valore_ente};{valore_provincia};{valore_regione};{valore_nazione}"

                    # Unexpected table headers
                    else:
                        csv_line = f"{kind};{name};{code};{year};wrong_table_header;wrong_table_header;wrong_table_header;wrong_table_header"

                except:
                    # Cannot parse table
                    csv_line = f"{kind};{name};{code};{year};parse_error;parse_error;parse_error;parse_error"

            csv_file.write(csv_line+'\n')

    csv_file.close()


def format_number(number: str) -> str:
    new_number = number.strip().replace('.', '').replace(',', '.')
    return new_number


if __name__ == '__main__':
    fetch()
    extract()
