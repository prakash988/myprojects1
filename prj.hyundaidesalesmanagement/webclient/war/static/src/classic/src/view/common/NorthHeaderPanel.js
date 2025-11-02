/**
 * NorthHeaderPanel
 *
 * @author Sreeraj Rajappan
 * @since 01-09-2017
 */
Ext.define('HDSM.view.common.NorthHeaderPanel', {
	extend: 'Ext.Container',
	alias: 'widget.hdsmNorthHeaderPanel',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.i18n.Localizator',
		// 'BC.utils.ResourceUtils',
		'Ext.Container',
		'Ext.form.field.Display',
		'Ext.layout.container.HBox',
		'HDSM.i18n',
		'HDSM.modelGen.session.BenutzerSessionInfoOTOModel',
		'HDSM.modelGen.system.SystemInfoOTOModel',
		'HDSM.view.bluelinkaktivierungsrate.BluelinkAktivierungsrate',
		'HDSM.view.kundenauftragsbank.Kundenauftragsbank',
		'HDSM.view.lwplaner.detail.AsfPlanerDetailTab'
	],

	uses: [
		'BC.component.DialogWindow',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BCQRZ.view.job.QuartzJobBrowseTab',
		'Ext.button.Button',
		'Ext.layout.container.VBox',
		'Ext.layout.container.boxOverflow.Scroller',
		// 'Ext.menu.Menu',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'Ext.toolbar.Toolbar',
		'HDSM.component.Button',
		'HDSM.component.common.MainMenuButton',
		'HDSM.component.common.MainSubMenuButton',
		'HDSM.component.common.MainSubmenu',
		'HDSM.view.admin.benutzer.BenutzerBrowseTab',
		'HDSM.view.admin.nachricht.NachrichtDetailTab',
		'HDSM.view.anfrage.browse.AnfrageBrowseTab',
		'HDSM.view.anfrageanlass.browse.AnfrageAnlassBrowseTab',
		'HDSM.view.dashboard.DashboardTab',
		'HDSM.view.fbcvfwplaner.browse.FbcVfwPlanerBrowseTab',
		'HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailTab',
		'HDSM.view.haendler.browse.HaendlerBrowseTab',
		'HDSM.view.haendler.detail.HaendlerDetailTab',
		'HDSM.view.lwplaner.browse.AsfPlanerBrowseTab',
		'HDSM.view.kulanzquote.browse.KulanzquoteBrowseTab',
		'HDSM.view.lwplaner.browse.LwPlanerBrowseTab',
		'HDSM.view.lwplaner.detail.LwPlanerDetailTab',
		'HDSM.view.main.MainTabPanel',
		'HDSM.view.meinefzg.browse.MeineFzgBrowseTab',
		'HDSM.view.penetrationsrate.PenetrationsRateTab',
		'HDSM.view.reportarchiv.browse.ReportArchivBrowseTab',
		'HDSM.view.retailforecasting.RetailForecastingErfassungTab',
		'HDSM.view.retailforecasting.RetailForecastingKanaleTab',
		'HDSM.view.retailforecasting.RetailForecastingLimitsZielelTab',
		'HDSM.view.vbmonitor.browse.VbMonitorBrowseTab',
		/* HPTASK solan 02-Apr-19 13:29  VbMonitor Detail */
		'HDSM.view.vbmonitor.detail.VbMonitorDetailTab',
		'HDSM.view.vfwfilialenplaner.browse.VfwFilialenPlanerBrowseTab',
		'HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailTab',
		'HDSM.view.vfwplaner.browse.VfwPlanerBrowseTab',
		'HDSM.view.vfwplaner.detail.VfwPlanerDetailTab'
	],

	layout: 'hbox',
	border: false,

	cls: 'main-header-hyundai',

	items: [
		{
			xtype: 'container',
			minWidth: 390,
			items: [
				{
					xtype: 'container',
					flex: 1,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'container',
							layout: { type: 'hbox', align: 'stretch' },
							height: 60,
							flex: 1,
							cls: 'header-text-hyundai',
							items: [
								{
									xtype: 'container',
									flex: 1,
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'container',
											border: false,
											width: 80,
											height: 60,
											margin: '10 0 0 15',
											cls: 'header-logo-hyundai'
										},
										{
											xtype: 'button',
											ui: 'header-text-button-hyundai',
											cls: 'header-text-button-hyundai',
											text: HDSM.i18n.text.SALES_MANAGEMENT_PORTAL,
											listeners: {
												render: function (aObj) {

													const logoEl = aObj.getEl();
													const createSystemInfoDialog = function () {

														const fSystemInfoOTO = HDSM.modelGen.system.SystemInfoOTOModel.metadata;
														const dialog = Ext.widget({
															xtype: 'bcDialogWindow',
															modal: true,
															title: 'System info',
															closable: false,
															closeAction: 'hide',
															items: [{
																xtype: 'bcFormPanel',
																defaults: {
																	xtype: 'bcDisplayField',
																	height: 20
																},
																items: [
																	{
																		fieldLabel: 'Version number',
																		metadata: fSystemInfoOTO.applicationVersion
																	},
																	{
																		fieldLabel: 'Build number',
																		metadata: fSystemInfoOTO.buildVersion
																	},
																	{
																		fieldLabel: 'Build date',
																		metadata: fSystemInfoOTO.buildDate
																	}
																],
																buttons: [
																	HDSM.component.Button.createButtonClose(function () {
																		dialog.hide();
																	})
																]
															}]
														});

														return dialog
													};

													logoEl.on('click', function () {
														const dlg = createSystemInfoDialog();
														dlg.down('bcFormPanel').setValues(BC.VersionInfo);
														dlg.show();
													});
												}
											}
										}
									]
								}
							]
						},
						{
							xtype: 'container',
							docked: 'top',
							cls: 'container-overflow',
							layout: {
								overflowHandler: 'scroller',
								type: 'hbox',
								align: 'start'
							},
							items: [
								{
									xtype: 'container',
									//cls: 'container-content',
									layout: {
										type: 'hbox'
									},
									defaults: {
										cls: 'main-menu-item',
										ui: 'hdsmTopControlToolbarBtn'
									},

									listeners: {
										render: function (menu) {
											Ext.suspendLayouts();

											let tbSeparator = {
												xtype: 'box',
												autoEl: 'div',
												style: 'background: #777;',
												height: 30,
												width: 10
											};
											const benutzerActionPermissions = BC.Benutzer.benutzerActionPermissions;
											const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
											const permissionEnabled = cPermissionLevel.ENABLED.name;

											if (!benutzerActionPermissions) {
												return;
											}

											menu.add({
												xtype: 'button',
												text: HDSM.i18n.text.common.menu.label.HOME,
												handler: function () {
													HDSM.view.main.MainTabPanel.openTab({
														xtype: 'hdsmDashboardTab',
														isSingleInstance: true
													})
												}
											}, tbSeparator);

											// Meine Fzg
											menu.add({
												xtype: 'button',
												text: HDSM.i18n.text.MEINE_FHZ,
												bind: {
													behavior: '{meineFzgRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsMeineFzg = {};

													if (rights && rights.BCnMeineFahrzeugeRecht) {
														rightsMeineFzg = rights.BCnMeineFahrzeugeRecht;
													}

													if (rightsMeineFzg.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmMeineFzgBrowseTab'
														})
													}
												}
											}, tbSeparator);


											let planerItems = [];

											planerItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: HDSM.i18n.text.LAGERWAGEN, //'LAGERWAGEN PLANER', //'Lagerwagen-Planer' , // HDSM.i18n.text.common.menu.label.LAGERWAGEN_PLANER,
												bind: {
													behavior: '{lwPlanerRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsPlaner = {};

													if (rights && rights.BCnLwPlanerRecht) {
														rightsPlaner = rights.BCnLwPlanerRecht;
													}

													if (rightsPlaner.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmLwPlanerBrowseTab',
															planerType: 'lw'
														})
													} else {
														if (rightsPlaner.ACCESS.permissionLevel === permissionEnabled) {
															HDSM.view.main.MainTabPanel.openTab({
																xtype: 'hdsmLwPlanerDetailTab',
																viewModel: {
																	data: {
																		/* HPTASK Solana 13-Feb-19 14:44   global variable*/
																		idHaendler: BC.Benutzer.idHaendler,
																		jahr: new Date().getFullYear(),
																	}
																},
																planerType: 'lw',
															})
														}
													}
												}
											});

											planerItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: HDSM.i18n.text.COMMON_MENU_LABEL_AUSSTELLUNGSFAHRZEUG,
												bind: {
													behavior: '{afsPlanerRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsPlaner = {};

													if (rights && rights.BCnLwPlanerRecht) {
														rightsPlaner = rights.BCnLwPlanerRecht;
													}

													if (rightsPlaner.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmAsfPlanerBrowseTab'
														})
													} else {
														if (rightsPlaner.ACCESS.permissionLevel === permissionEnabled) {
															HDSM.view.main.MainTabPanel.openTab({
																xtype: 'hdsmAsfPlanerDetailTab',
																viewModel: {
																	data: {
																		/* HPTASK Solana 13-Feb-19 14:44   global variable*/
																		idHaendler: BC.Benutzer.idHaendler,
																		jahr: new Date().getFullYear(),
																	}
																},
																planerType: 'asf',
															})
														}
													}
												}
											});

											planerItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: HDSM.i18n.text.VORFUHRWAGEN,
												bind: {
													behavior: '{vfwPlanerRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsPlaner = {};

													if (rights && rights.BCnVfwPlanerRecht) {
														rightsPlaner = rights.BCnVfwPlanerRecht;
													}

													if (rightsPlaner.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmVfwPlanerBrowseTab',
															planerType: 'vfw'
														})
													} else {
														if (rightsPlaner.ACCESS.permissionLevel === permissionEnabled) {
															HDSM.view.main.MainTabPanel.openTab({
																xtype: 'hdsmVfwPlanerDetailTab',
																viewModel: {
																	data: {
																		/* HPTASK Solana 13-Feb-19 14:44   global variable*/
																		idHaendler: BC.Benutzer.idHaendler,
																		jahr: new Date().getFullYear(),
																	}
																},
																planerType: 'vfw'
															})
														}
													}
												}
											});

											planerItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: HDSM.i18n.text.VORFUHRWAGEN_FILIALEN,
												bind: {
													behavior: '{vfwFilialenPlanerRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsPlaner = {};

													if (rights && rights.BCnVfwFillialenPlanerRecht) {
														rightsPlaner = rights.BCnVfwFillialenPlanerRecht;
													}

													if (rightsPlaner.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmVfwFilialenPlanerBrowseTab',
															planerType: 'vfwf'
														})
													} else {
														if (rightsPlaner.ACCESS.permissionLevel === permissionEnabled) {
															HDSM.view.main.MainTabPanel.openTab({
																xtype: 'hdsmVfwFilialenPlanerDetailTab',
																viewModel: {
																	data: {
																		idHaendler: BC.Benutzer.idHaendler,
																		jahr: new Date().getFullYear(),
																	}
																},
																planerType: 'vfwf'
															})
														}
													}
												}
											});

											planerItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: HDSM.i18n.text.FLEET_BUSINESS_CENTER_VFW,
												bind: {
													behavior: '{fbcVfwPlanerRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsPlaner = {};

													if (rights && rights.BCnVfwPlanerRecht) {
														rightsPlaner = rights.BCnVfwPlanerRecht;
													}

													if (rightsPlaner.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmFbcVfwPlanerBrowseTab',
															planerType: 'fbcvfw'
														})
													} else {
														if (rightsPlaner.ACCESS.permissionLevel === permissionEnabled) {
															HDSM.view.main.MainTabPanel.openTab({
																xtype: 'hdsmFbcVfwPlanerDetailTab',
																viewModel: {
																	data: {
																		/* HPTASK Solana 13-Feb-19 14:44   global variable*/
																		idHaendler: BC.Benutzer.idHaendler,
																		jahr: new Date().getFullYear(),
																	}
																},
																planerType: 'fbcvfw'
															})
														}
													}
												}
											});

											if (planerItems.length) {
												menu.add({
													xtype: 'hdsmMainMenuButton',
													text: HDSM.i18n.text.PLANER,
													bind: {
														behavior: '{planerBehavior}'
													},
													menu: {
														xtype: 'hdsmMainSubmenu',
														items: planerItems
													}
												});
											}

											/* HPTASK solan 02-Apr-19 13:27 Open detail tab VbMonitor, delete after real data */
											/*menu.add({
												xtype: 'button',
												text: 'VbMonitorDetail',
												handler: function () {
													HDSM.view.main.MainTabPanel.openTab({
														xtype: 'hdsmVbMonitorDetailTab'
													})
												}
											}, tbSeparator);*/

											menu.add({
												xtype: 'button',
												text: HDSM.i18n.text.MONITOR_VOLUMENBONUS1,
												bind: {
													behavior: '{vbMonitorRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsPlaner = {};

													if (rights && rights.BCnVbMonitorRecht) {
														rightsPlaner = rights.BCnVbMonitorRecht;
													}

													if (rightsPlaner.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmVbMonitorBrowseTab'
														})
													}
												}
											}, tbSeparator);

											// /* STAMMDATEN */
											let stammdatenItems = [];
											if (permissionEnabled === benutzerActionPermissions.viewBenutzerListPermissionLevel) {
												stammdatenItems.push({
													xtype: 'hdsmMainSubMenuButton',
													text: HDSM.i18n.text.admin.menu.label.BENUTZER,
													bind: {
														behavior: '{viewBenutzerBehavior}'
													},
													handler: function () {
														HDSM.MainTabPanel.openTab({ xtype: 'hdsmBenutzerBrowseTab' });
													}
												});

											}

											stammdatenItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: HDSM.i18n.text.HANDLER,
												bind: {
													behavior: '{haendlerRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsPlaner = {};

													if (rights && rights.BCnHaendlerRecht) {
														rightsPlaner = rights.BCnHaendlerRecht;
													}

													// if shown browse
													if (rightsPlaner.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.MainTabPanel.openTab({ xtype: 'hdsmHaendlerBrowseTab' });
													}
													// if go to view directly
													else if (rightsPlaner.ACCESS.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmHaendlerDetailTab',
															viewModel: {
																data: {
																	idHaendler: BC.Benutzer.idHaendler
																}
															}
														})
													}
												}
											});

											if (permissionEnabled === benutzerActionPermissions.viewBenutzerListPermissionLevel) {
												stammdatenItems.push({
													xtype: 'hdsmMainSubMenuButton',
													text: HDSM.i18n.text.NACHRICHT,
													bind: {
														behavior: '{viewBenutzerBehavior}'
													},
													handler: function () {
														HDSM.MainTabPanel.openTab({ xtype: 'hdsmNachrichtDetailTab' });
													}
												});
											}

											stammdatenItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: HDSM.i18n.text.REPORT_ARCHIV,
												bind: {
													behavior: '{reportArchiveRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsReportArchive = {};

													if (rights && rights.BCnReportArchivRecht) {
														rightsReportArchive = rights.BCnReportArchivRecht;
													}

													if (rightsReportArchive.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmReportArchivBrowseTab'
														})
													}
												}
											});

											if (permissionEnabled === benutzerActionPermissions.viewBenutzerListPermissionLevel) {
												stammdatenItems.push({
													xtype: 'hdsmMainSubMenuButton',
													text: HDSM.i18n.text.JOBS,
													bind: {
														behavior: '{viewBenutzerBehavior}'
													},
													handler: function () {
														HDSM.MainTabPanel.openTab({
															xtype: 'bcqrzQuartzJobBrowseTab',
															viewModel: {
																data: {
																	controllerUrl: 'system'
																}
															}
														});
													}
												});
											}



											/* HPTASK vladi 10. 7. 2019 8:52 - test views for View Monitor-Volumenbonus   */
											// if (1 === 1) {
											// 	stammdatenItems.push({
											// 		xtype: 'hdsmMainSubMenuButton',
											// 		text: 'test',
											// 		handler: function () {
											// 			HDSM.MainTabPanel.openTab({ xtype: 'hdsmBasicGrid' });
											// 		}
											// 	});
											// }
											// if (1 === 1) {
											// 	stammdatenItems.push({
											// 		xtype: 'hdsmMainSubMenuButton',
											// 		text: 'test2',
											// 		handler: function () {
											// 			HDSM.MainTabPanel.openTab({ xtype: 'hdsmTable' });
											// 		}
											// 	});
											// }


											if (stammdatenItems.length) {
												menu.add({
													xtype: 'hdsmMainMenuButton',
													text: HDSM.i18n.text.admin.menu.label.STAMMDATEN,
													menu: {
														xtype: 'hdsmMainSubmenu',
														items: stammdatenItems
													}
												});
											}

											// // Report-Archiv
											// menu.add({
											// 	xtype: 'button',
											// 	text: HDSM.i18n.text.REPORT_ARCHIV,
											// 	bind: {
											// 		behavior: '{reportArchiveRecht}'
											// 	},
											// 	handler: function () {
											// 		const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
											// 		let rightsReportArchive = {};
											//
											// 		if (rights && rights.BCnReportArchivRecht) {
											// 			rightsReportArchive = rights.BCnReportArchivRecht;
											// 		}
											//
											// 		if (rightsReportArchive.BROWSE.permissionLevel === permissionEnabled) {
											// 			HDSM.view.main.MainTabPanel.openTab({
											// 				xtype: 'hdsmReportArchivBrowseTab'
											// 			})
											// 		}
											// 	}
											// }, tbSeparator);

											// Retail-Forecasting
											let retailForecastingItems = [];

											retailForecastingItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: 'Übersicht',
												bind: {
													behavior: '{retailForecastUebersichtRecht}'
												},
												handler: function () {
													HDSM.MainTabPanel.openTab({ xtype: 'hdsmRetailForecastingUebersichtTab' });
												}
											});

											retailForecastingItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: 'Erfassung',
												bind: {
													behavior: '{retailForecastErfassungRecht}'
												},
												handler: function () {
													HDSM.MainTabPanel.openTab({ xtype: 'hdsmRetailForecastingErfassungTab' });
												}
											});

											retailForecastingItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: 'Kanäle',
												bind: {
													behavior: '{retailForecastVertriebKanalRecht}'
												},
												handler: function () {
													HDSM.MainTabPanel.openTab({ xtype: 'hdsmRetailForecastingKanaleTab' });
												}
											});

											retailForecastingItems.push({
												xtype: 'hdsmMainSubMenuButton',
												text: 'Limits/Ziele',
												bind: {
													behavior: '{retailForecastLimitZieleRecht}'
												},
												handler: function () {
													HDSM.MainTabPanel.openTab({ xtype: 'hdsmRetailForecastingLimitsZieleTab' });
												}
											});

											if (retailForecastingItems.length) {
												menu.add({
													xtype: 'hdsmMainMenuButton',
													text: 'Retail-Forecasting',
													bind: {
														behavior: '{retailForecastingBehavior}'
													},
													menu: {
														xtype: 'hdsmMainSubmenu',
														items: retailForecastingItems
													}
												});
											}

											// Meine Fzg
											menu.add({
												xtype: 'button',
												text: HDSM.i18n.text.common.menu.label.KUNDENAUFTRAGSBANK,
												bind: {
													behavior: '{kundenauftragsbankRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
													let rightsKundenauftragsbank;

													if (rights && rights.BCnKundenauftragsbankRecht) {
														rightsKundenauftragsbank = rights.BCnKundenauftragsbankRecht;
													}

													if (rightsKundenauftragsbank && rightsKundenauftragsbank.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmKundenauftragsbank'
														})
													}
												}
											}, tbSeparator);

											const anfragenItems = [
												{
													xtype: 'hdsmMainSubMenuButton',
													text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.menu.label|Anfragen##"),
													bind: {
														behavior: '{anfrageRecht}'
													},
													handler: function () {
														const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
														let rightsAnfragen;

														if (rights && rights.BCnAnfrageRecht) {
															rightsAnfragen = rights.BCnAnfrageRecht;
														}

														if (rightsAnfragen && rightsAnfragen.BROWSE.permissionLevel === permissionEnabled) {
															HDSM.view.main.MainTabPanel.openTab({
																xtype: 'hdsmAnfrageBrowseTab'
															})
														}
													}
												}, {
													xtype: 'hdsmMainSubMenuButton',
													text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$Anfrage-Anlass||Anfrage-Anlass##"),
													bind: {
														behavior: '{anfrageAnlassRecht}'
													},

													handler: function () {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmAnfrageAnlassBrowseTab'
														});
													}
												},
												{
													xtype: 'hdsmMainSubMenuButton',
													text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$Anfrage-Anlass||Kulanzquote##"),
													bind: {
														behavior: '{kulanzquoteRecht}'
													},

													handler: function () {
														const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
														let rightsKulanzquote = {};

														if (rights && rights.BCnKulanzquoteRecht) {
															rightsKulanzquote = rights.BCnKulanzquoteRecht;
														}

														if (rightsKulanzquote.BROWSE.permissionLevel === permissionEnabled) {
															HDSM.view.main.MainTabPanel.openTab({
																xtype: 'hdsmKulanzquoteBrowseTab'
															});
														}
													}
												}];

											if (anfragenItems.length) {
												menu.add({
													xtype: 'hdsmMainMenuButton',
													text:  BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.menu.label|Kulanzmodul##"),

													menu: {
														xtype: 'hdsmMainSubmenu',
														items: anfragenItems
													}
												});
											}

											// menu.add({
											// 	xtype: 'button',
											// 	text:  BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.menu.label|Anfragen##"),
											// 	bind: {
											// 		behavior: '{anfrageRecht}'
											// 	},
											// 	handler: function () {
											// 		const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);
											// 		let rightsAnfragen;
											//
											// 		if (rights && rights.BCnAnfrageRecht) {
											// 			rightsAnfragen = rights.BCnAnfrageRecht;
											// 		}
											//
											// 		if (rightsAnfragen && rightsAnfragen.BROWSE.permissionLevel === permissionEnabled) {
											// 			HDSM.view.main.MainTabPanel.openTab({
											// 				xtype: 'hdsmAnfrageBrowseTab'
											// 			})
											// 		}
											// 	}
											// }, tbSeparator);

											// TODO
											menu.add({
												xtype: 'button',
												text: HDSM.i18n.text.common.menu.label.BLUELINK_AKTIVIERUNGSRATE,
												bind: {
													behavior: '{bluelinkAktivierungsrateRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);

													let rightsBluelinkAktivierungsrate = {};
													if (rights && rights.BCnBluelinkAktivierungsrateRecht) {
														rightsBluelinkAktivierungsrate = rights.BCnBluelinkAktivierungsrateRecht;
													}

													if (rightsBluelinkAktivierungsrate && rightsBluelinkAktivierungsrate.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmBluelinkAktivierungsrate'
														})
													}
												}
											}, tbSeparator);

											menu.add({
												xtype: 'button',
												text: HDSM.i18n.text.COMMON_MENU_LABEL_PENETRATIONS_RATE,
												tooltip: HDSM.i18n.text.COMMON_MENU_TOOLTIP_PENETRATIONS_RATE_LEASING_FINANZIERUNG,
												bind: {
													behavior: '{penetrationsRateRecht}'
												},
												handler: function () {
													const rights = menu.up('hdsmMain').getViewModel().get(HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.rights.name);

													let rightsPenetrationsRate = {};
													if (rights && rights.BCnPenetrationsRateRecht) {
														rightsPenetrationsRate = rights.BCnPenetrationsRateRecht;
													}

													if (rightsPenetrationsRate && rightsPenetrationsRate.BROWSE.permissionLevel === permissionEnabled) {
														HDSM.view.main.MainTabPanel.openTab({
															xtype: 'hdsmPenetrationsRate'
														})
													}
												}
											}, tbSeparator);

											Ext.resumeLayouts();
										}
									}
								}
							]
						}
					]
				}
			]
		},
		{
			xtype: 'container',
			flex: 1,
			minWidth: 300,
			layout: {
				type: 'vbox',
				align: 'end'
			},
			style: {
				// borderLeft: 'solid 1px #c7b6a4',
			},
			items: [
				{
					xtype: 'toolbar',
					padding: 0,
					defaults: {
						border: false,
						margin: '0'
					},
					cls: 'header-menu-toolbar',
					items: [
						'->',
						{
							xtype: 'button',
							iconCls: 'fa fa-user-o',
							overCls: null,
							handleMouseEvents: false,
							margin: BC.Benutzer[HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.isCustomerBenutzer.name] === true
								? '0 1 0 0'
								: '0',
							text: Ext.String.format(
								'{0}: {1}', BC.i18n.text.common.grid.col.user.TITLE,
								BC.Benutzer[HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata.displayName.name]
							)
						},
						'-',
						/* LPTASK juraj.mosko 25.04.2019 15:47 not implemented right now  */
						// {
						// 	xtype: 'button',
						// 	text: HDSM.i18n.text.common.menu.label.HELP,
						// 	iconCls: 'fa fa-question-circle',
						// 	arrowCls: '',
						// 	listeners: {
						// 		render: function (btn) {
						// 			const manualMenuItems = [];
						//
						// 			BC.Benutzer.benutzerManualList.forEach(function (item) {
						// 				manualMenuItems.push({
						// 					xtype: 'hdsmMainSubMenuButton',
						// 					textAlign: 'left',
						// 					text: item.benutzerManualType.text,
						// 					handler: function () {
						// 						BC.utils.ResourceUtils.downloadDocument(
						// 							{ url: 'system/readBenutzerManual.downmedia' },
						// 							{ manual: item.benutzerManualType },
						// 							true, // download process info,
						// 							undefined
						// 						);
						// 						this.up().hide();
						// 					}
						// 				})
						// 			});
						//
						// 			btn.setMenu({
						// 				xtype: 'menu',
						// 				items: manualMenuItems
						// 			})
						// 		}
						// 	}
						// },
						// '-',
						{
							xtype: 'toolbar',
							border: null,
							modeBehavior: undefined,
							bind: {
								behavior: '{changeBenutzerRollePermission}'
							},
							items: [
								{
									xtype: 'button',
									iconCls: 'fa fa-cogs',
									border: false,
									text: HDSM.i18n.text.common.menu.label.ROLLE,
									hidden: true,
									handler: 'changeBenutzerLoginPossibilities',
									modeBehavior: undefined,
									bind: {
										behavior: '{changeBenutzerRollePermission}'
									}
								},
								'-'
							]
						},
						{
							xtype: 'button',
							iconCls: 'fa fa-sign-out',
							text: HDSM.i18n.text.ABMELDEN,
							handler: 'onLogout'
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'hbox'
							},
							margin: '17 0 0 0',
							cls: 'header-menu-datenstand',
							maxHeight: 18,
							items: [
								{
									xtype: 'button',
									maxHeight: 14,
									minWidth: 14,
									padding: 0,
									text: 'i',
									style: 'border-radius: 7px;',
									handler: 'showDatensatnd',
									cls: 'header-menu-datenstand-button',
								},
								{
									xtype: 'displayfield',
									padding: '0 2',
									value: HDSM.i18n.text.DATENSTAND + ':'

								},
								{
									xtype: 'displayfield',
									padding: '0 10 0 3',
									bind: {
										value: '{data.lastImportedDatenstand}'
									}
								}
							]
						},
						{
							xtype: 'container',
							bind: {
								hidden: '{data.showInformationABoutNewerNotImportedDatenstandDirectlyInTheHeader}'
							},
							layout: {
								type: 'hbox'
							},
							margin: 0,
							cls: 'header-menu-datenstand',
							maxHeight: 18,
							items: [
								{
									xtype: 'displayfield',
									padding: '0 2 0 17',
									value: HDSM.i18n.text.IMPORTIERT + ':'

								},
								{
									xtype: 'displayfield',
									padding: '0 2 0 10',
									bind: {
										value: '{data.timestampWhenLastImportedDatenstandWasImportedForTheFirstTime}'
									}
								}
							]
						},
						{
							xtype: 'container',
							bind: {
								hidden: '{!data.showInformationABoutNewerNotImportedDatenstandDirectlyInTheHeader}'
							},
							layout: {
								type: 'hbox'
							},
							margin: 0,
							cls: 'header-menu-datenstand-red',
							maxHeight: 18,
							items: [
								{
									xtype: 'component',
									width: 17,
								},
								{
									xtype: 'displayfield',
									value: HDSM.i18n.text.BEREIT_ZUM_IMPORT + ':',
								},
								{
									xtype: 'component',
									width: 2
								},
								{
									xtype: 'displayfield',
									bind: {
										value: '{data.timestampWhenNewerNotImportedDatenstandWasPreparedForImportByHmdIt}'
									},
								},
								{
									xtype: 'component',
									width: 10
								}
							]
						}
					]
				}
			]
		},
		{
			xtype: 'container',
			border: false,
			width: 210,
			height: 85,
			margin: '0 0 0 5',
			cls: 'header-image-hyundai'
		}
	]
});
