package dev.fp.italygov.util;

import dev.fp.italygov.core.HtmlParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HtmlParserTest {

    private final String columnName = "Valore Ente";
    private final String rowName = "Intervento Erariale (m.p.c.)";
    private final String noCell = """
                <!DOCTYPE html>
                        <head/>
                        <body>
                            <table>
                                <tr> 
                                    <th>A1</th>
                                    <th>B1</th>
                                </tr>
                                <tr>
                                    <td>A2</td>
                                    <td>B2</td>
                                </tr>
                                <tr>
                                    <td>A3</td>
                                    <td>A3</td>
                                </tr>
                            </table>
                            <table class="table table-striped table-bordered table-condensed">
                                <tr>
                                    <td class="tftit">&nbsp;</td>
                                    <th class="tftit" scope="col">Valore Ente</th>
                                    <th class="tftit" scope="col">Diff.% Ente/Prov.</th>
                                </tr>
                                <tr>
                                    <td class="tftitvert">Intervento</td>
                                    <td class="ad">1</td>
                                    <td class="ad">2</td>
                                </tr>
                                <tr>
                                    <td class="tftitvert">Intervento</td>
                                    <td class="ad">3</td>
                                    <td class="ad">4</td>
                                </tr>
                            </table>
                        </body>
                        </html>
            """;
    private final String oneCell = """
                <!DOCTYPE html>
                        <head/>
                        <body>
                        <table>
                            <tr> 
                                <th>A1</th>
                                <th>B1</th>
                            </tr>
                            <tr>
                                <td>A2</td>
                                <td>B2</td>
                            </tr>
                            <tr>
                                <td>A3</td>
                                <td>A3</td>
                            </tr>
                        </table>
                        <table class="table table-striped table-bordered table-condensed">
                            <tr>
                                <td class="tftit">&nbsp;</td>
                                <th class="tftit" scope="col">Valore Ente</th>
                                <th class="tftit" scope="col">Diff.% Ente/Prov.</th>
                            </tr>
                            <tr>
                                <td class="tftitvert">Intervento Regionale (m.p.c.)</td>
                                <td class="ad">1</td>
                                <td class="ad">2</td>
                            </tr>
                            <tr>
                                <td class="tftitvert">Intervento Erariale (m.p.c.)</td>
                                <td class="ad">3</td>
                                <td class="ad">4</td>
                            </tr>
                        </table>
                    </body>
                </html>
            """;
    private final String twoCells = """
                <!DOCTYPE html>
                    <head/>
                    <body>
                        <table>
                            <tr> 
                                <th>A1</th>
                                <th>B1</th>
                            </tr>
                            <tr>
                                <td>A2</td>
                                <td>B2</td>
                            </tr>
                            <tr>
                                <td>A3</td>
                                <td>A3</td>
                            </tr>
                        </table>
                        <table class="table table-striped table-bordered table-condensed">
                            <tr>
                                <td class="tftit">&nbsp;</td>
                                <th class="tftit" scope="col">Valore Ente</th>
                                <th class="tftit" scope="col">Diff.% Ente/Prov.</th>
                            </tr>
                            <tr>
                                <td class="tftitvert">Intervento Erariale (m.p.c.)</td>
                                <td class="ad">1</td>
                                <td class="ad">2</td>
                            </tr>
                            <tr>
                                <td class="tftitvert">Intervento Erariale (m.p.c.)</td>
                                <td class="ad">3</td>
                                <td class="ad">4</td>
                            </tr>
                        </table>
                    </body>
                </html>
            """;


    // OLMENETA_CO_1030260620_1998.html
    String originalHTML = """
                            <!DOCTYPE html>
                            <html lang="it" dir="ltr">
            
                            <head>
                            <meta charset="iso-8859-1">
                            <meta name="viewport" content="width=device-width, initial-scale=1.0">
                            <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
                            <meta http-equiv="X-UA-Compatible" content="IE=edge">
                            <meta http-equiv="cache-control" content="no-cache" />
                            <link rel="shortcut icon" href="/weblib/favicon.ico" type="image/vnd.microsoft.icon">
                            <meta http-equiv="X-UA-Compatible" content="IE=7" />
                            <title>Finanza locale | Dipartimento per gli Affari Interni e Territoriali</title>
            
                            <!-- CSS -->
                            <link rel="stylesheet" type="text/css" href="/weblib/css/jquery-ui.min.css" media="screen">
                            <!--<link rel="stylesheet" type="text/css" href="/weblib/css/bootstrap.css" media="screen">-->
                            <link rel="stylesheet" type="text/css" href="/css/bootstrap_v3.4.1.css" media="screen">
                            <link rel="stylesheet" type="text/css" href="/weblib/css/font-awesome.min.css" media="screen">
                            <link rel="stylesheet" type="text/css" href="/weblib/css/slidepushmenus-component.css" media="screen">
                            <link rel="stylesheet" type="text/css" href="/weblib/css/slidepushmenus-default.css" media="screen">
                            <link rel="stylesheet" type="text/css" href="/weblib/css/dait.css" media="screen">
            
                            <link rel="stylesheet" type="text/css" href="/apps/css/styleFLOC.css" media="screen">
                            <link rel="stylesheet" type="text/css" href="/apps/css/visualizeFLOC.css" media="screen">
                            <link rel="stylesheet" type="text/css" href="/css/aggiunte.css" media="screen">
                            <link rel="stylesheet" type="text/css" href="/css/stampa.css" media="print">
                            <link rel="stylesheet" type="text/css" href="/apps/css/datatables_custom.css" /><!--no su weblib in quanto diversi da eligendo-->
                            <!-- HTML5 element support for IE6-8 -->
                            <!--[if lt IE 9]><script src="/weblib/js/respond.min.js"></script><![endif]-->
                            <!--[if lt IE 9]><script src="/weblib/js/html5shiv-printshiv.min.js"></script><![endif]-->
            
                            <!-- Script javascript -->
                            <script type="text/javascript" src="/weblib/js/jquery.min.js"></script>
                            <script type="text/javascript" src="/weblib/js/jquery-ui.min.js"></script>
                            <script type="text/javascript" src="/weblib/js/jquery.once.js"></script>
            
                            <script type="text/javascript" src="/weblib/js/dait.js" ></script>
                            <!-- Script floc VANNO DOPO quelli del dait -->\s
                            <script type="text/javascript" src="/js/floc.js" ></script>
                            <script type="text/javascript" src="/apps/js/modernizr.custom.js"></script>
                            <!--<script type="text/javascript" src="/apps/js/bootstrap.js"></script>-->
                            <script type="text/javascript" src="/apps/js/bootstrap_v3.4.1.min.js"></script>\s
                            <link rel="stylesheet" href="/apps/css/easy-autocomplete.css" media="screen">
                            <script type="text/javascript" src="/apps/js/easy-autocomplete.min.js"></script>
                            <script type="text/javascript" src="/apps/js/datatables.min.js"></script><!--no su weblib in quanto diversi da eligendo-->
                            </head>
                            <body class="html front navbar-is-fixed-top cbp-spmenu-push" onload="stratificazioneChg();">
                            <div class="hiddenBox"> <a id="inizio"></a><a href="#contentIntCenter" title="Vai al contenuto della pagina" accesskey="x">Vai al contenuto della pagina</a> | <a href="#menu2" title="Vai al men&ugrave; di secondo livello" accesskey="y">Vai al men&ugrave; di secondo livello</a> </div>
            
                            <!-- Burger menu -->
                            <div class="burger-wrapper">
                              <button type="button" id="show-menu" class="nav-burger" data-toggle="offcanvas" data-target=".navbar-collapse" title="accedi al menu"> <span class="icon-bar"></span> <span class="icon-bar"></span> <span class="icon-bar"></span> <span class="icon-bar-menu">MENU</span> </button>
                            </div>
            
                            <!-- Contenitore del menu che comparirà da sinistra -->
                            <div class="region region-push-menu">
                              <section id="block-system-main-menu" class="block block-system block-menu clearfix">
                                <ul class="menu nav cbp-spmenu cbp-spmenu-vertical cbp-spmenu-left">
                                  <li class="first leaf"><a href="/daithome/" title="Sito Dipartimento">Home</a></li>
                                  <li class="expanded active-trail dropdown"><a href="/daithome/" title="Aree tematiche" class="active-trail dropdown-toggle" data-target="#" data-toggle="dropdown">Aree tematiche <span class="dait-toggle-caret pull-right fa fa-chevron-down"></span></a>
                                    <ul class="dropdown-menu">
                                      <li class="first leaf"><a href="/daithome/elezioni" title="Sito Dipartimento-elezioni">Le elezioni</a></li>
                                      <li class="leaf"><a href="/daithome/territorio-e-autonomie-locali" title="Sito Dipartimento-autonomie">Le autonomie locali</a></li>
                                      <li class="leaf active-trail active"><a href="/daithome/finanza-locale" title="Sito Dipartimento-finanza locale" class="active-trail active">La finanza locale</a></li>
                                      <li class="last leaf"><a href="/daithome/servizi-demografici" title="Sito Dipartimento-Demografici">I servizi demografici</a></li>
                                    </ul>
                                  </li>
                                  <li class="last expanded dropdown"><a href="/daithome/" title="Organizzazione" data-target="#" class="dropdown-toggle" data-toggle="dropdown">Organizzazione <span class="dait-toggle-caret pull-right fa fa-chevron-down"></span></a>
                                    <ul class="dropdown-menu">
                                      <li class="first leaf"><a href="/daithome/dait" title="Sito Dipartimento">Dipartimento per gli Affari Interni e Territoriali</a></li>
                                      <li class="leaf"><a href="/daithome/dait/uffici-di-diretta-collaborazione-con-il-capo-dipartimento" title="Uffici di diretta collaborazione con il Capo Dipartimento">Uffici di diretta collaborazione con il Capo Dipartimento</a></li>
                                      <li class="leaf"><a href="/daithome/dait/direzione-centrale-gli-uffici-territoriali-del-governo-le-autonomie-locali" title="Direzione Centrale per gli Uffici Territoriali del Governo per le Autonomie Locali">Direzione Centrale per gli Uffici Territoriali del Governo per le Autonomie Locali</a></li>
                                      <li class="leaf"><a href="/daithome/dait/direzione-centrale-dei-servizi-elettorali" title="Direzione Centrale dei Servizi Elettorali">Direzione Centrale dei Servizi Elettorali</a></li>
                                      <li class="leaf"><a href="/daithome/dait/direzione-centrale-della-finanza-locale" title="Direzione Centrale della Finanza Locale">Direzione Centrale della Finanza Locale</a></li>
                                      <li class="last leaf"><a href="/daithome/dait/direzione-centrale-dei-servizi-demografici" title="Direzione Centrale dei Servizi Demografici">Direzione Centrale dei Servizi Demografici</a></li>
                                    </ul>
                                  </li>
                                  <li class="last leaf" target="_blank"><a href="http://www.interno.gov.it/it/amministrazione-trasparente" title="" class="last leaf" target="_blank">Amministrazione trasparente</a></li>
                                </ul>
                              </section>
                            </div>
                            <!-- Div necessario per l'effetto oscuramento all'apertura del menu di sinistra (vedi script javascript) -->
                            <div id="black-overlay"></div>
            
                            <!-- Header DAIT -->
                            <header id="navbar" role="banner" class="navbar navbar-fixed-top navbar-default header-dait">
                              <div class="header--top">
                                <div class="container">
                                  <div class="region region-header-top">
                                    <section id="block-block-2" class="block block-block clearfix">
                                      <p><a href="http://www.governo.it/"><strong>Governo italiano</strong></a> &nbsp;<a href="http://www.interno.gov.it/it">Ministero dell'Interno</a></p>
                                    </section>
                                  </div>
                                </div>
                              </div>
                              <div class="header--main">
                                <div class="container">
                                  <div class="row">
                                    <div class="col-sm-8 col-xs-9 header-main-siteinfo">
                                      <div class="logo-title-group-wrapper clearfix">\s
                                      	<div class="logo_wrapper">
                                        <a class="logo navbar-btn pull-left" href="/daithome/" title="Home">\s
                                        	<img src="/weblib/images/logo.svg" alt="Home">\s
                                        </a>
                                        </div>\s
                                        <a class="name navbar-brand" href="/daithome/" title="Home">
                                        	<p>Dipartimento per gli Affari</p>
                                        	<p>Interni e Territoriali</p>
                                        </a>\s
                                      </div>
                                    </div>
                                  </div>
                                </div>
                              </div>
                            </header>
                            <div class="wrapper-all-content">\s
                            <!--  contenuti della pagina floc INIZIO -->
            
            
                            <div id="welPath">
                            <div id="path">
                            <div class="container">
                            <a class="pathNrm" title="" href="/daithome/">Home</a><span class="sep"></span>
                            <a class="pathNrm" title="Home Direzione Centrale Finanza Locale" href="/daithome/finanza-locale">Finanza Locale</a><span class="sep"></span>
                              <a class="pathNrm" title="banche dati Enti Locali" href="/banchedati.html">Banche dati enti locali</a>
                            </div>
                            </div>
                            </div>
            
            
                            <div class="container-fluid">
            
                            <div class="row">
                            <!--<section class="col-md-3">-->
                            <section id="menuSx" class="col col-lg-3 col-md-3 col-sm-12 col-xs-12">
            
                            <!--
                            <div id="left">
                            <div id="leftContent">
                            -->     \s
            
            
                            <!-- menu2 -->\s
            
                            <a name="menu2" id="menu2"></a>
            
                            <nav class="navbar navbar-default" role="navigation">
                              <div class="navbar-header">
                                <button type="button" class="navbar-toggle" data-toggle="collapse" data-target="#main-menu" title="accedi al menu"> <span class="sr-only"></span> <span class="icon-bar"></span> <span class="icon-bar"></span> <span class="icon-bar"></span> </button>
                              </div>
                              <div class="collapse navbar-collapse" id="main-menu">
                                <ul class="menu nav secondary-menu cbp-spmenu-vertical">
                                  <!--<li class="active leaf expanded dropdown open"><a href="#" title="" >Banche dati enti locali</a>
                                    <ul class="dropdown-menu dropdown-open" style="display:block;">-->
                            			<li class="first leaf"><a href="/apps/floc.php/in/cod/1" title="Trasferimenti">Trasferimenti erariali e Attribuzioni di risorse<!-- da federalismo fiscale delle amministrazioni provinciale, nonchè attribuzioni da fondo di solidariet&agrave; comunale e contributi per i comuni--></a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/41" title="Fondo di Solidarietà Comunale">Fondo di Solidarietà Comunale</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/6" title="Anagrafe">Anagrafe enti</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/7" title="Pagamenti">Pagamenti</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/5" title="Mutui">Mutui</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/38" title="Rendiconti">Rendiconto proventi violazioni codice della strada</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/3" title="Certificati Preventivi">Certificati Preventivi</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/4" title="Certificati Consuntivi">Certificati Consuntivi</a></li>
            
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/8" title="Indicatori Finanziari">Indicatori Finanziari</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/29" title="Province e Città metropolitane - dati finanziari utili per i bilanci di previsione 2016">Province e Città metropolitane - dati finanziari utili per i bilanci di previsione 2016</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/24" title="Comuni - Modifica Regime Esenzione IMU Terreni Agricoli Montani e Parzialmente Montani">Comuni - Modifica Regime Esenzione IMU Terreni Agricoli Montani e Parzialmente Montani</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/18" title="Comuni - confronto trasferimenti erariali 2010-2011">Comuni - confronto trasferimenti erariali 2010-2011</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/20" title="Spending review comuni">Spending review comuni</a></li>
                            						<li class="leaf"><a href="/apps/floc.php/in/cod/17" title="ICI Rurale - Definizione dei recuperi per gli anni 2009/2010">ICI Rurale - Definizione dei recuperi per gli anni 2009/2010</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/11" title="CC Addizionale comunale IRPEF">C/C Addizionale comunale IRPEF</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/13" title="Base imponibile ICI per l'anno 2007">ICI - Base imponibile anno 2007</a></li>
                            			<li class="leaf"><a href="/apps/floc.php/in/cod/12" title="Stima del maggior gettito ICI per l'anno 2007 - DL 262/2006">ICI - Stima potenziale maggior gettito 2007</a></li>
            
                            			<!--<li class="active leaf expanded dropdown"><a href="/" title="" data-target="#" class="dropdown-toggle" data-toggle="dropdown">Fondo Solidarietà Comunale anni precedenti<span class="dait-toggle-caret pull-right fa fa-chevron-down"></span></a>
                            				<ul class="dropdown-menu">
                            					<li class="first leaf"><a href="/apps/floc.php/in/cod/31">Fondo di Solidarietà Comunale 2017 - Alimentazione e Riparto - Dati DPCM del 25 maggio 2017</a></li>
                                            	<li class="leaf"><a href="/apps/floc.php/in/cod/30">Fondo di Solidarietà Comunale 2017 - Dati finanziari utili per la predisposizione del bilancio 2017</a></li>
                            					<li class="leaf"><a href="/apps/floc.php/in/cod/28">Fondo di Solidarietà Comunale dati anno 2016</a></li>
                                                <li class="leaf"><a href="/apps/floc.php/in/cod/27">Fondo di solidarietà comunale 2015 - Dati DPCM del 10 settembre 2015</a></li>
                            					<li class="leaf"><a href="/apps/floc.php/in/cod/26">Fondo di solidarietà comunale 2015 - Riepilogo al 15 luglio 2015</a></li>
                            					<li class="leaf"><a href="/apps/floc.php/in/cod/25">Fondo di solidarietà comunale 2015 - Riepilogo al 15 aprile 2015</a></li>
                            					<li class="leaf"><a href="/apps/floc.php/in/cod/23">Fondo di solidarietà comunale 2014</a></li>
                            					<li class="last leaf"><a href="/apps/floc.php/in/cod/9">Fondo di solidarietà comunale 2013</a></li>
                            				</ul>
                            			</li>-->
            
            
                                    <!--</ul>
                                  </li>-->
            
                                </ul>
                              </div>
                            </nav>
            
            
            
            
                            <!-- menu2 FINE -->
            
            
                            <!--
                            </div>
                            </div>
                            -->
            
                            </section>
                            <!--<section class="col-md-9">-->
                            <section class="col col-lg-9 col-md-9 col-sm-12 col-xs-12">
                            <div id="contentIntCenter">
                              <div id="center">
                                <h2 class="acentro">Indicatori Finanziari</h2>
                            <div class="acentro"></div>
                            <table class="quadro_dati_ente"><tr><td rowspan="2">
                            <img src="/img/cartine/if_ita03min.gif" alt="cartina italia" />
                            </td><td rowspan="2">
                            <img src="/img/cartine/if_reg03026.gif" alt="cartina regionale" />
                            </td><td class="adestra">Anno: </td><td class="asinistra"><span class="titoliblu">1998</span></td><td >&nbsp;</td><td class="adestra">Ente selezionato: </td><td class="asinistra"><span class="titoliblu">OLMENETA (CR)</span></td></tr><tr><td class="adestra">Tipo Ente:</td><td class="asinistra"><span class="titoliblu">COMUNE</span></td><td >&nbsp;</td><td class="adestra">Codice Ente: </td><td class="asinistra"><span class="titoliblu">1030260620</span></td></tr><tr><td class="acentro" colspan="7"><strong>Estrazione dati al 30/09/2025 17:01:39</strong></td></tr></table><br />
                            <div class="acentro">Provincia:\s
                            					<span class="titoliblu">CREMONA</span> Regione:\s
                            					<span class="titoliblu">LOMBARDIA</span><br /><span>Fascia demografica: </span>
                            					<span class="titoliblu">2</span>
                            					<br /><span>Tipo certificato: </span>
                            					<span class="titoliblu">Consuntivo</span>
                            					</div><br /><table  class="table table-striped table-bordered table-condensed"  >
                            <tr><td class="tftit">&nbsp;</td><th class="tftit" scope="col">Valore Ente</th><th class="tftit" scope="col">Diff.% Ente/Prov.</th><th class="tftit" scope="col">Valore Provincia</th><th class="tftit" scope="col">Diff.% Ente/Reg.</th><th class="tftit" scope="col">Valore Regione</th><th class="tftit" scope="col">Diff.% Ente/Naz.</th><th class="tftit" scope="col">Valore Nazione</th></tr><tr><td class="tftitvert">Pressione Finanziaria (m.p.c.)</td><td class="ad">             606.133,76</td><td class="ad"> -12,53</td><td class="ad">             692.974,05</td><td class="ad"> -26,18</td><td class="ad">             821.079,65</td><td class="ad"> -16,65</td><td class="ad">             727.232,01</td></tr><tr><td class="tftitvert">Pressione Tributaria (m.p.c.)</td><td class="ad">             389.543,52</td><td class="ad">  -5,15</td><td class="ad">             410.676,97</td><td class="ad"> -26,66</td><td class="ad">             531.143,15</td><td class="ad">  -9,42</td><td class="ad">             430.065,70</td></tr><tr><td class="tftitvert">Intervento Erariale (m.p.c.)</td><td class="ad">             398.847,13</td><td class="ad"> -22,24</td><td class="ad">             512.894,04</td><td class="ad"> -19,16</td><td class="ad">             493.408,92</td><td class="ad"> -27,06</td><td class="ad">             546.787,30</td></tr><tr><td class="tftitvert">Intervento Regionale (m.p.c.)</td><td class="ad">                 180,47</td><td class="ad"> -98,92</td><td class="ad">              16.647,68</td><td class="ad"> -98,99</td><td class="ad">              17.784,92</td><td class="ad"> -99,90</td><td class="ad">             185.234,10</td></tr><tr><td class="tftitvert">Velocità riscossione entrate proprie (%)</td><td class="ad">                  69,44</td><td class="ad">  14,06</td><td class="ad">                  60,88</td><td class="ad">  23,91</td><td class="ad">                  56,04</td><td class="ad">  27,34</td><td class="ad">                  54,53</td></tr><tr><td class="tftitvert">Velocità gestione spese correnti (%)</td><td class="ad">                  83,54</td><td class="ad">   5,33</td><td class="ad">                  79,31</td><td class="ad">   3,80</td><td class="ad">                  80,48</td><td class="ad">   2,45</td><td class="ad">                  81,54</td></tr><tr><td class="tftitvert">Indice di autonomia finanziaria generale (%)</td><td class="ad">                  59,93</td><td class="ad">   6,00</td><td class="ad">                  56,54</td><td class="ad">  -2,43</td><td class="ad">                  61,42</td><td class="ad">  21,71</td><td class="ad">                  49,24</td></tr><tr><td class="tftitvert">Indice di autonomia impositiva con l'I.C.I. (%)</td><td class="ad">                  38,52</td><td class="ad">  14,95</td><td class="ad">                  33,51</td><td class="ad">  -3,05</td><td class="ad">                  39,73</td><td class="ad">  32,28</td><td class="ad">                  29,12</td></tr></table>
                            <br />
                            <div><strong>Note a commento dei dati</strong></div><div>Tutti i dati sono calcolati con riferimento alla specifica fascia demografica di appartenenza dell'ente<br /><i>(convenzionalmente e sinteticamente indicata con i numeri da 1 a 12):</i><br />- ex art. 156, comma 1 del tuoel e considerando la popolazione Istat  del penultimo anno precedente rispetto allesercizio finanziario cui
                            si riferisce il certificato al rendiconto di bilancio</div>
                            <br />
                            <br /><div><strong>PRESSIONE FINANZIARIA: </strong>somma delle entrate tributarie ed extra tributarie rapportata alla popolazione. Valore in media procapite (m.p.c.) espresso in EURO;</div><div><strong>PRESSIONE TRIBUTARIA: </strong>entrate tributarie rapportate alla popolazione. Valore in media procapite (m.p.c.) espresso in EURO;</div><div><strong>INTERVENTO ERARIALE: </strong>trasferimenti statali rapportati alla popolazione. Valore in media procapite (m.p.c.) espresso in EURO;</div><div><strong>INTERVENTO REGIONALE: </strong>trasferimenti regionali rapportati alla popolazione. Valore in media procapite (m.p.c.)  espresso in EURO;</div><div><strong>VELOCITA' DI RISCOSSIONE DELLE ENTRATE PROPRIE: </strong>somma della riscossione delle entrate tributarie e delle entrate extratributarie rapportata alla somma degli accertamenti delle entrate tributarie e delle entrate extratributarie. Valore in percentuale (%);</div><div><strong>VELOCITA' DI GESTIONE DELLE SPESE CORRENTI: </strong>pagamenti in conto competenza delle spese correnti rapportati agli impegni delle spese correnti. Valore in percentuale (%);</div><div><strong>AUTONOMIA FINANZIARIA: </strong>somma delle entrate tributarie ed entrate extratributarie rapportata alla somma delle entrate tributarie, delle entrate derivanti da contributi e trasferimenti correnti e delle entrate extratributarie. Valore in percentuale (%);</div><div><strong>AUTONOMIA IMPOSITIVA: </strong>entrate tributarie rapportate alla somma delle entrate tributarie, delle entrate derivanti da contributi e trasferimenti correnti e delle entrate extratributarie. Valore in percentuale (%).</div><div class="acentro"><a href="/apps/floc.php/in/cod/8"><i class="fa fa-search" aria-hidden="true"></i>
                            &nbsp;&nbsp;Effettua una nuova selezione</a></div>  </div>
                            </div>
            
                            </section>
                            </div>
            
            
                            </div>
                            <!--  contenuti della pagina floc FINE -->
                            </div>
                            <div class="wrapper-footer-top clearboth">
                              <div class="container">
                                <div class="region region-footer-top">
                                  <section id="block-block-3" class="block block-block clearfix">
                                    <ul>
                                      <li><a href="http://www.cortecostituzionale.it/" target="_blank" title="Vai al sito della Corte Costituzionale"><img alt="Corte Costituzionale" src="/weblib/images/CC.png" /></a></li>
                                      <li><a href="http://www.giustizia-amministrativa.it/" target="_blank" title="Vai al sito di Giustizia Amministrativa"><img alt="Giustizia Amministrativa" src="/weblib/images/GA.png" /></a></li>
                                      <li><a href="http://www.gazzettaufficiale.it//" target="_blank" title="Vai al sito della Gazzetta Ufficiale"><img alt="Gazzetta Ufficiale" src="/weblib/images/GU.png" /></a></li>
                                      <li><a href="http://www.normattiva.it/" target="_blank" title="Vai al sito di Normattiva"><img alt="Normattiva" src="/weblib/images/NA.png" /></a></li>
                                      <li><a href="http://www.fatturapa.gov.it/export/fatturazione/it/" target="_blank" title="Vai al sito di Fattura PA"><img alt="Fattura PA" src="/weblib/images/FA.png" /></a></li>
                                    </ul>
                                  </section>
                                </div>
                              </div>
                            </div>
            
            
                            <!-- Footer DAIT -->
                            	<footer class="footer ">
                            		<div class="container">
                            			<div class="row">
                            				<div class="col-xs-12">
                            					<a class="logo navbar-btn pull-left" href="/daithome/" title="Home">
                            						<img src="/weblib/images/logo.svg" alt="Home"/>
                            					</a>
                            					<a class="name navbar-brand" href="/daithome/" title="Home">
                            						<p>Dipartimento per gli Affari</p>
                            						<p>Interni e Territoriali</p>
                            					</a>
                            				</div>
                            			</div>
                            			<div class="row">
                            				<div class="region region-footer">
                            					<section id="block-block-1" class="block block-block col-sm-3 clearfix">
                            						<h2 class="block-title">Contatti</h2>
                            						<p><span class="fa fa-map-marker fa-lg"></span>&nbsp;&nbsp;<a href="http://osm.org/go/xcXpHSn9O?m=" target="_blank">Piazza del Viminale, 1 -&nbsp;00184 Roma</a></p>
                            						<p><span class="fa fa-envelope fa-lg"></span>&nbsp;&nbsp;<a href="mailto:dait@pec.interno.it">dait@pec.interno.it</a></p>
                            					</section>
                            					<section id="block-menu-menu-menu-link-footer1" class="block block-menu col-sm-3 clearfix">
                            						<h2 class="block-title">Aree tematiche</h2>
                            						<ul class="menu nav">
                            							<li class="first leaf"><a href="/daithome/territorio-e-autonomie-locali" title="" class="first leaf">Le autonomie locali</a></li>
                            							<li class="leaf"><a href="/daithome/elezioni" title="" class="leaf">Le elezioni</a></li>
                            							<li class="leaf"><a href="/daithome/finanza-locale" title="" class="leaf">La finanza locale</a></li>
                            							<li class="last leaf"><a href="/daithome/servizi-demografici" title="" class="last leaf">I servizi demografici</a></li>
                            						</ul>
                            					</section>
                            					<section id="block-menu-menu-link-footer" class="block block-menu col-sm-3 clearfix">
                            						<h2 class="block-title">Organizzazione</h2>
                            						<ul class="menu nav">
                            							<li class="first leaf"><a href="/daithome/dait/uffici-di-diretta-collaborazione-con-capo-dipartimento" title="" class="first leaf">Uffici di diretta collaborazione con il Capo Dipartimento</a></li>
                            							<li class="leaf"><a href="/daithome/dait/direzione-centrale-per-uffici-territoriali-del-governo-e-per-le-autonomie-locali" title="" class="leaf">Direzione Centrale per gli Uffici Territoriali del Governo e per le Autonomie Locali</a></li>
                            							<li class="leaf"><a href="/daithome/dait/direzione-centrale-per-i-servizi-elettorali" title="" class="leaf">Direzione Centrale per i Servizi Elettorali</a></li>
                            							<li class="leaf"><a href="/daithome/dait/direzione-centrale-per-finanza-locale" title="" class="leaf">Direzione Centrale per la Finanza Locale</a></li>
                            							<li class="leaf"><a href="/daithome/dait/direzione-centrale-per-i-servizi-demografici" title="" class="leaf">Direzione Centrale per i Servizi Demografici</a></li>
                            							<li class="last leaf"><a href="/daithome/prefetture" title="" class="last leaf">Mappa delle Prefetture</a></li>
                            						</ul>
                            					</section>
                            					<section id="block-menu-menu-link-utili" class="block block-menu col-sm-3 clearfix">
                            						<h2 class="block-title">Link utili</h2>
                            						<ul class="menu nav">
                            							<li class="first leaf" target="_blank"><a href="http://www.parlamento.it/home" title="" class="first leaf" target="_blank">Parlamento Italiano</a></li>
                            							<li class="leaf" target="_blank"><a href="http://www.cortedicassazione.it/corte-di-cassazione/it/recentissime_corte.page" title="" class="leaf" target="_blank">Corte di Cassazione</a></li>
                            							<li class="leaf" target="_blank"><a href="http://www.anticorruzione.it/portal/public/classic/" title="" class="leaf" target="_blank">A.N.A.C. - Autorità Nazionale Anticorruzione</a></li>
                            							<li class="leaf" target="_blank"><a href="https://europa.eu/european-union/index_it" title="" class="leaf" target="_blank">Unione Europea</a></li>
                            							<li class="leaf" target="_blank"><a href="https://curia.europa.eu/jcms/jcms/j_6/it/" title="" class="leaf" target="_blank">CVRIA - Corte di giustizia dell'Unione Europea</a></li>
                            							<li class="leaf" target="_blank"><a href="http://www.echr.coe.int/Pages/home.aspx?p=home" title="" class="leaf" target="_blank">Corte Europea dei Diritti dell&#039;Uomo</a></li>
                            							<li class="last leaf" target="_blank"><a href="https://www.agid.gov.it/" title="Agenzia per l'Italia digitale" class="last leaf" target="_blank">AGID - Agenzia per l'Italia digitale</a></li>
                            						</ul>
                            					</section>
                            				</div>
                            			</div>
                            		</div>
                            	</footer>
                            <!-- Footer DAIT -->
            
                            </body></html>
            """;


    // By name ----------

    @Test
    public void testGetTableCellByName_From_Original_HTML() {
        HtmlParser extractor = new HtmlParser();
        String value = extractor.getTableCellByName(columnName, rowName, originalHTML);
        assertEquals("398.847,13", value);
    }

    @Test
    public void testGetTableCellByName_noCell() {
        HtmlParser extractor = new HtmlParser();
        String value = extractor.getTableCellByName(columnName, rowName, noCell);
        assertNull(value);
    }

    @Test
    public void testGetTableCellByName_oneCell() {
        HtmlParser extractor = new HtmlParser();
        String value = extractor.getTableCellByPosition(1, 2, 1, oneCell);
        assertEquals("3", value);
    }

    @Test
    public void testGetTableCellByName_twoCell() {
        HtmlParser extractor = new HtmlParser();
        assertThrows(Exception.class, () -> extractor.getTableCellByName(columnName, rowName, twoCells));
    }

    // By position ----------

    @Test
    public void testGetTableCellByPosition_From_Original_HTML() {
        HtmlParser extractor = new HtmlParser();
        String value = extractor.getTableCellByPosition(1, 3, 1, originalHTML);
        assertEquals("398.847,13", value);
    }

    @Test
    public void testGetTableCellByPosition_noCell() {
        HtmlParser extractor = new HtmlParser();
        assertNull(extractor.getTableCellByPosition(1, 99, 99, noCell));
    }

    @Test
    public void testGetTableCellByPosition_oneCell() {
        HtmlParser extractor = new HtmlParser();
        String value = extractor.getTableCellByPosition(1, 2, 1, oneCell);
        assertEquals("3", value);
    }

}

