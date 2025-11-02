/**
 * NorthHeaderPanel
 *
 * @author Sreeraj Rajappan
 * @since 01-09-2017
 */
Ext.define('PSAFS.view.common.NorthHeaderPanel', {
	extend: 'Ext.Container',
	alias: 'widget.psafsNorthHeaderPanel',

	requires: [
		'BC.EnumMetadata',
		'BC.component.DialogWindow',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'BC.utils.MessageUtils',
		'BC.utils.ResourceUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.layout.container.boxOverflow.Scroller',
		'Ext.menu.Menu',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'Ext.toolbar.Toolbar',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel',
		'PSAFS.modelGen.system.SystemInfoOTOModel',
		'PSAFS.utils.MandantUtils',
		'PSAFS.utils.RequestUtils',
		'PSAFS.view.admin.AdminDetailTab',
		'PSAFS.view.admin.car.ExternalCarBrowseTab',
		'PSAFS.view.admin.customer.CustomerContractConditionImportDialog',
		'PSAFS.view.admin.customerContractPeriodSplit.CustomerContractPeriodSplit',
		'PSAFS.view.admin.external.ExternalSystemLogBrowseTab',
		'PSAFS.view.admin.model.CarModelBrowseTab',
		'PSAFS.view.admin.model.CarModelSetBrowseTab',
		'PSAFS.view.advertisingSubsidy.ApplicationAdvertisingSubsidyBrowseTab',
		'PSAFS.view.carbonus.CustomerCarBonusBrowseTab',
		'PSAFS.view.common.component.MainMenuButton',
		'PSAFS.view.common.component.MainSubMenuButton',
		'PSAFS.view.common.component.MainSubmenu',
		'PSAFS.view.contact.ContactBrowseTab',
		'PSAFS.view.customer.CustomerBrowseTab',
		'PSAFS.view.customer.performance.CustomerPerformanceBrowseTab',
		'PSAFS.view.customer.user.CustomerUserBrowseTab',
		'PSAFS.view.customerContractCondition.CustomerContractConditionBrowseTab',
		'PSAFS.view.customerUser.note.CustomerUserNotesTab',
		'PSAFS.view.dashboard.DashboardTab',
		'PSAFS.view.dealer.DealerBrowseTab',
		'PSAFS.view.externalBankProduct.ExternalBankProductBrowseTab',
		'PSAFS.view.main.MainTabPanel',
		'PSAFS.view.news.NewsBrowseTab',
		'PSAFS.view.report.CustomerContactReportSetupReport',
		'PSAFS.view.report.contactFrequency.ContactFrequencyReport',
		'PSAFS.view.report.customerContactFrequency.CustomerContactFrequencyReport',
		'PSAFS.view.report.customerPerformance.CustomerPerformanceReport',
		'PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReport',
		'PSAFS.view.selection.CustomerSelectionBrowseTab'
	],

	uses: [
		'PSAFS.view.contract.ContractBrowseTab',
		'PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateBrowseTab',
		'PSAFS.view.customerUser.contract.CurrentCustomerContractDetailTab',
		'PSAFS.view.customerUser.person.ContactPersonsTab',
		'PSAFS.view.selection.CustomerSelectionAssistantDialog'
	],

	cls: PSAFS.utils.MandantUtils.getMandantUI('main-header-', BC.userContext),

	layout: 'hbox',
	border: false,

	items: [
		{
			xtype: 'container',
			border: false,
			width: 90,
			height: 80,
			margin: '10 0 0 15',
			cls: 'activeLink ' + PSAFS.utils.MandantUtils.getMandantUI('header-logo-', BC.userContext)
		},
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
							items: [
								{
									xtype: 'container',
									cls: PSAFS.utils.MandantUtils.getMandantUI('header-text-', BC.userContext) + (BC.User.isCustomerUser ? '-customer' : ''),
									flex: 1,
									listeners: {
										render: function (aObj) {
											var logoEl = aObj.getEl(),
												createSystemInfoDialog = function () {

													var fSystemInfoOTO = PSAFS.modelGen.system.SystemInfoOTOModel.metadata,
														dialog = Ext.widget({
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
																	PSAFS.component.Button.createButtonClose(function () {
																		dialog.hide();
																	})
																]
															}]
														});

													return dialog
												};

											logoEl.on('click', function () {
												var dlg = createSystemInfoDialog();
												dlg.down('bcFormPanel').setValues(BC.VersionInfo);
												dlg.show();
											});
										}
									}
								},
								{
									xtype: 'toolbar',
									cls: PSAFS.utils.MandantUtils.getMandantUI('main-header-', BC.userContext),
									padding: 0,
									defaults: {
										border: false,
										margin: '0',
										ui: PSAFS.utils.MandantUtils.getMandantUI('top-toolbar-button-', BC.userContext)
									},
									items: [
										'->',
										{
											xtype: 'button',
											iconCls: 'fa fa-user-o',
											overCls: null,
											handleMouseEvents: false,
											margin: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] === true
												? '0 1 0 0'
												: '0',
											text: Ext.String.format(
												'{0}: {1}', BC.i18n.text.common.grid.col.user.TITLE,
												BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.displayName.name]
											)
										},
										'-',
										{
											xtype: 'button',
											text: PSAFS.i18n.text.common.menu.label.HELP,
											iconCls: 'fa fa-question-circle',
											arrowCls: '',
											listeners: {
												render: function (btn) {
													var manualMenuItems = [],
														userActionPermissions = BC.User.userActionPermissions,
														cPermissionLevel = BC.EnumMetadata.permissionLevel.constants,
														ui = PSAFS.utils.MandantUtils.getMandantUI('psafsTopControlToolbarBtn-', BC.userContext);

													BC.User.userManualList.forEach(function (item) {
														manualMenuItems.push({
															xtype: 'psafsMainSubMenuButton',
															textAlign: 'left',
															text: item.userManualType.text,
															ui: ui,
															handler: function () {
																var me = this;
																BC.utils.ResourceUtils.downloadDocument(
																	{ url: 'system/readUserManual.downmedia' },
																	{ manual: item.userManualType },
																	true, // download process info,
																	undefined,
																	{ mandantContext: me.lookupViewModel().get('mandantContext') }
																);
																this.up().hide();
															}
														})
													});

													if (userActionPermissions.generateKamSalesAreaReportPermissionLevel === cPermissionLevel.ENABLED.name) {
														manualMenuItems.push({
															xtype: 'psafsMainSubMenuButton',
															text: PSAFS.i18n.text.common.menu.label.GENERATEKAMSALESAREAREPORT,
															ui: ui,
															handler: function () {
																var me = this;
																BC.utils.ResourceUtils.generateAndDownloadDocument({
																	tContext: me.up('psafsMain').getViewModel().get('tContext'),
																	context: { mandantContext: me.lookupViewModel().get('mandantContext') },
																	requestConfig: {
																		tContext: me.up('psafsMain').getViewModel().get('tContext'),
																		url: 'system/generateKamSalesAreaReport.json',
																		params: {}
																	}
																}, true);

																this.up().hide();
															}
														});
													}

													btn.setMenu({
														xtype: 'menu',
														cls: PSAFS.utils.MandantUtils.getMandantUI('button-menu-', BC.userContext),
														items: manualMenuItems
													})
												}
											}
										},
										'-',
										{
											xtype: 'toolbar',
											border: null,
											modeBehavior: undefined,
											bind: {
												behavior: '{changeUserRolePermission}'
											},
											items: [
												{
													xtype: 'button',
													iconCls: 'fa fa-cogs',
													border: false,
													ui: PSAFS.utils.MandantUtils.getMandantUI('top-toolbar-button-', BC.userContext),
													text: PSAFS.i18n.text.common.menu.label.ROLE,
													hidden: true,
													handler: 'changeUserLoginPossibilities',
													modeBehavior: undefined,
													bind: {
														behavior: '{changeUserRolePermission}'
													}
												},
												'-'
											]
										},
										{
											xtype: 'toolbar',
											border: null,
											modeBehavior: undefined,
											bind: {
												behavior: '{changeUserPasswordPermission}'
											},
											items: [
												{
													xtype: 'button',
													border: false,
													text: PSAFS.i18n.text.common.menu.label.CHANGEPASSWORD,
													ui: PSAFS.utils.MandantUtils.getMandantUI('top-toolbar-button-', BC.userContext),
													iconCls: 'fa fa-address-card',
													margin: '0 1 0 0',
													handler: 'onChangePassword',
													modeBehavior: undefined,
													bind: {
														behavior: '{changeUserPasswordPermission}'
													}
												},
												'-'
											]
										},
										{
											xtype: 'button',
											iconCls: 'fa fa-sign-out',
											text: PSAFS.i18n.text.common.menu.text.LOGOUT,
											handler: 'onLogout'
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
									cls: 'container-content',
									layout: {
										type: 'hbox'
									},
									defaults: {
										cls: 'main-menu-item',
										ui: PSAFS.utils.MandantUtils.getMandantUI('psafsTopControlToolbarBtn-', BC.userContext)
									},

									listeners: {
										render: function (menu) {
											var showMandantNotYetImplementedWarning = function () {
												BC.utils.MessageUtils.showNotYetImplementedWarning();
											};

											Ext.suspendLayouts();

											var tbSeparator = {
													xtype: 'box',
													autoEl: 'div',
													style: 'background: #777;',
													height: 30,
													width: 1
												},
												userActionPermissions = BC.User.userActionPermissions,
												cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;

											//HPTASK 2018-09-21 ADAM tbSeparator redundant definition: null is used below. Is it intended?
											tbSeparator = null;

											if (!userActionPermissions) {
												return;
											}

											menu.add({
												xtype: 'button',
												text: PSAFS.i18n.text.common.menu.label.HOME,
												handler: function () {
													PSAFS.view.main.MainTabPanel.openTab({
														xtype: 'psafsDashboardTab',
														isSingleInstance: true
													})
												}
											}, tbSeparator);


											/* CUSTOMER PORTAL */
											var permissionEnabled = cPermissionLevel.ENABLED.name;
											if (permissionEnabled === userActionPermissions.viewCurrentCustomerContractPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CURRENT_CUSTOMER_CONTRACT,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCurrentCustomerContractDetailTab' })
													}
												}, tbSeparator);
											}


											/* CUSTOMER CONTRACT EMPLOYEE CERTIFICATE */
											if (permissionEnabled === userActionPermissions.viewCustomerContractEmployeeCertificateListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerContractEmployeeCertificateBrowseTab' })
													}
												}, tbSeparator);
											}

											/* CUSTOMER USER */
											if (permissionEnabled === userActionPermissions.viewCustomerUserListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CUSTOMER_USER,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerUserBrowseTab' })
													}
												}, tbSeparator);
											}

											/* CONTACT PERSON */
											if (permissionEnabled === userActionPermissions.viewSystemContactPersonListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CONTACT_PERSONS,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsContactPersonsTab' });
													}
												}, tbSeparator);
											}

											/* NOTES */
											if (permissionEnabled === userActionPermissions.viewCustomerUserNotesPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CUSTOMER_USER_NOTES,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerUserNotesTab' });
													}
												}, tbSeparator);
											}

											/* DELETE CURRENT CUSTOMER */
											if (permissionEnabled === userActionPermissions.deleteCurrentCustomerUserPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.DELETE_CURRENT_CUSTOMER_USER1,
													handler: function () {
														Ext.Msg.confirm(
															PSAFS.i18n.text.customer.deleteuser.title.DELETE_CURRENT_CUSTOMER_USER1,
															PSAFS.i18n.text.customer.deleteuser.msg.DELETE_CURRENT_CUSTOMER_USER,
															function (button) {
																if (button === 'yes') {
																	BC.utils.RequestUtils
																		.ajax({
																			url: 'customer/deleteCurrentCustomerUser.json',
																			params: {
																				userContext: BC.userContext
																			},
																			context: {
																				mandantContext: BC.userContext
																			}
																		})
																		.then(function (result) {
																				if (result.success) {
																					menu.up('psafsMain').getController().logoutFromApplication();
																				}
																			}
																		)
																		.done();
																}
															}, this);

													}
												}, tbSeparator);
											}

											/* CUSTOMERS */
											if (permissionEnabled === userActionPermissions.viewCustomerListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CUSTOMER,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerBrowseTab' });
													}
												}, tbSeparator);
											}

											/* CONTACT */
											if (permissionEnabled === userActionPermissions.viewContactListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CONTACT,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsContactBrowseTab' });
													}
												}, tbSeparator);
											}

											/* DEALERS */
											if (permissionEnabled === userActionPermissions.viewDealerListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.DEALER,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsDealerBrowseTab' });
													}
												}, tbSeparator);
											}

											/* CUSTOMER CONTRACTS */
											if (permissionEnabled === userActionPermissions.viewCustomerContractListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CONTRACT,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsContractBrowseTab' });
													}
												}, tbSeparator);
											}

											/* CAR BONUS APPLICATIONS */
											if (permissionEnabled === userActionPermissions.viewCarBonusApplicationListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CARBONUSAPPLICATIONS,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerCarBonusBrowseTab' });
													}
												}, tbSeparator);
											}

											/* WKZ */
											if (permissionEnabled === userActionPermissions.viewCarBonusApplicationAdvertisingSubsidyListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.APPLICATIONADVERTISINGSUBSIDY,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsApplicationAdvertisingSubsidyBrowseTab' });
													}
												}, tbSeparator);
											}

											/* CUSTOMER PERFORMANCE */
											if (permissionEnabled === userActionPermissions.viewCustomerPerformanceListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.CUSTOMERPERFORMANCE,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerPerformanceBrowseTab' });
													}
												}, tbSeparator);
											}

											/* Global customer users */
											if (permissionEnabled === userActionPermissions.viewGlobalCustomerUserListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.GLOBAL_CUSTOMER_USER,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerUserBrowseTab' });
													}
												}, tbSeparator);
											}

											/* TASKS */
											if (permissionEnabled === userActionPermissions.viewTaskListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.TASK,
													handler: function () {
														showMandantNotYetImplementedWarning()
													}
												}, tbSeparator);
											}

											/* NEWS */
											if (permissionEnabled === userActionPermissions.viewNewsListPermissionLevel) {
												menu.add({
													xtype: 'button',
													text: PSAFS.i18n.text.common.menu.label.NEWS,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsNewsBrowseTab' });
													}
												}, tbSeparator);
											}

											/* REPORT */

											var reportItems = [];

											if (permissionEnabled === userActionPermissions.generateUserLoginStatisticsReportPermissionLevel) {
												reportItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.USERLOGINSTATISTICS,
													handler: function () {
														PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReport.getViewModel().set('mandantContext', BC.userContext);
														PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReport.show()
													}
												});
											}

											if (permissionEnabled === userActionPermissions.generateCustomerContactReportPermissionLevel) {
												reportItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.KAMCUSTOMERCONTACT,
													handler: function () {
														PSAFS.view.report.CustomerContactReportSetupReport.getViewModel().set('mandantContext', BC.userContext);
														PSAFS.view.report.CustomerContactReportSetupReport.show();
													}
												});
											}

											if (permissionEnabled === userActionPermissions.generateContactFrequencyReportPermissionLevel) {
												reportItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.KAMCONTACTFREQUENCY,
													handler: function () {
														PSAFS.view.report.contactFrequency.ContactFrequencyReport.getViewModel().set('mandantContext', BC.userContext);
														PSAFS.view.report.contactFrequency.ContactFrequencyReport.show();
													}
												});
											}

											if (permissionEnabled === userActionPermissions.generateContactFrequencyPerCustomerReportPermissionLevel) {
												reportItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.KAMCONTACTFREQUENCYPERCUSTOMER,
													handler: function () {
														PSAFS.view.report.customerContactFrequency.CustomerContactFrequencyReport.getViewModel().set('mandantContext', BC.userContext);
														PSAFS.view.report.customerContactFrequency.CustomerContactFrequencyReport.show();
													}
												});
											}

											if (permissionEnabled === userActionPermissions.generateCustomerPerformanceReportPermissionLevel) {
												reportItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.CUSTOMERPERFORMANCEREPORT,
													handler: function () {
														PSAFS.view.report.customerPerformance.CustomerPerformanceReport.getViewModel().set('mandantContext', BC.userContext);
														PSAFS.view.report.customerPerformance.CustomerPerformanceReport.show()
													}
												});
											}

											if (reportItems.length) {
												menu.add({
													xtype: 'psafsMainMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.REPORTS,
													menu: {
														xtype: 'psafsMainSubmenu',
														items: reportItems
													}
												}, tbSeparator);
											}

											/* SELECTION ASSISTANT */

											var selectionItems = [];

											if (permissionEnabled === userActionPermissions.viewCustomerSelectionListPermissionLevel) {
												selectionItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.MANAGESELECTIONS,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerSelectionBrowseTab' });
													}
												});
											}

											if (permissionEnabled === userActionPermissions.customerInterestsModificationPermissionLevel) {
												selectionItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.MODIFYINTERESTS,
													handler: function () {
														PSAFS.view.selection.CustomerSelectionAssistantDialog.lookupViewModel().set('mandantContext', BC.userContext);
														PSAFS.view.selection.CustomerSelectionAssistantDialog.show();
													}
												});
											}

											if (selectionItems.length) {
												menu.add({
													xtype: 'psafsMainMenuButton',
													text: PSAFS.i18n.text.common.menu.label.SELECTIONASSISTENT,
													menu: {
														xtype: 'psafsMainSubmenu',
														items: selectionItems
													}
												}, tbSeparator);
											}


											/* ADMIN */
											var adminItems = [],
												importMenuItems = [],
												conditionMenuItems = [];

											var importHandlerFn = function (url, processText, processTitle, successMsg) {

												Ext.MessageBox.confirm(processTitle, PSAFS.i18n.text.admin.msg.IMPORTCONFIRMTEXT, function (btn) {
													if (btn === 'yes') {
														PSAFS.utils.RequestUtils.sendProcessAsyncRequest({
															url: url,
															params: {
																userContext: BC.userContext
															},
															processText: processText,
															processTitle: processTitle,
															statusInterval: 3000,
															refreshType: 'progress',
															finishCallbackFn: function (result, success) {
																if (success) {
																	BC.utils.MessageUtils.showMsgBox({
																		type: BC.utils.MessageUtils.types.INFO,
																		msg: successMsg
																	});
																}
															}
														});
													}
												});
											};

											var exportHandlerFn = function (url, processTitle) {

												Ext.MessageBox.confirm(processTitle, PSAFS.i18n.text.admin.msg.EXPORTCONFIRMTEXT, function (btn) {
													if (btn === 'yes') {
														PSAFS.utils.RequestUtils.sendProcessAsyncRequest({
															url: url,
															params: {
																userContext: BC.userContext
															},
															processText: BC.i18n.text.common.msg.docGeneration.TEXT,
															processTitle: processTitle,
															statusInterval: 3000,
															refreshType: 'progress',
															finishCallbackFn: function (result, success) {
																if (success) {
																	BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia", {
																		docId: result.data
																	}, true, null, { mandantContext: BC.userContext });
																}
															}
														});
													}
												});
											};

											if (permissionEnabled === userActionPermissions.viewUserListPermissionLevel) {
												adminItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.USERS,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsAdminDetailTab' });
													}
												});
											}

											if (permissionEnabled === userActionPermissions.viewCarModelListPermissionLevel) {
												adminItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.CAR_MODEL,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCarModelBrowseTab' });
													}
												});
											}

											if (permissionEnabled === userActionPermissions.viewCarModelSetListPermissionLevel) {
												adminItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.CAR_MODEL_SET,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCarModelSetBrowseTab' });
													}
												});
											}

											if (permissionEnabled === userActionPermissions.viewExternalCarListPermissionLevel) {
												adminItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.CAR_DIALOG,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsExternalCarBrowseTab' });
													}
												});
											}
											if (permissionEnabled === userActionPermissions.viewExternalBankProductListPermissionLevel) {
												adminItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.PSA_BANK_PRODUKTE1,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsExternalBankProductBrowseTab' });
													}
												});
											}

											if (permissionEnabled === userActionPermissions.importArcadDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.ARCADIMPORTLABEL,
													handler: function () {
														importHandlerFn('admin/importArcadData.json', PSAFS.i18n.text.admin.menu.label.ARCADIMPORTRUNNING,
															PSAFS.i18n.text.admin.menu.text.ARCADIMPORTTEXT, PSAFS.i18n.text.admin.menu.text.ARCADIMPORTSUCCESS);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.importSsoDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.SSOIMPORTLABEL,
													handler: function () {
														importHandlerFn('admin/importSsoData.json', PSAFS.i18n.text.admin.menu.label.SSOIMPORTRUNNING,
															PSAFS.i18n.text.admin.menu.text.SSOIMPORTTEXT, PSAFS.i18n.text.admin.menu.text.SSOIMPORTSUCCESS);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.importDialogDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.DIALOGIMPORTLABEL,
													handler: function () {
														importHandlerFn('admin/importDialogData.json', PSAFS.i18n.text.admin.menu.label.DIALOGIMPORTRUNNING,
															PSAFS.i18n.text.admin.menu.text.DIALOGIMPORTTEXT, PSAFS.i18n.text.admin.menu.label.DIALOGIMPORTSUCCESS);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.importEssorDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.ESSORIMPORTLABEL,
													handler: function () {
														importHandlerFn('admin/importEssorData.json', PSAFS.i18n.text.admin.menu.label.ESSORIMPORTRUNNING,
															PSAFS.i18n.text.admin.menu.label.ESSORIMPORTTEXT, PSAFS.i18n.text.admin.menu.label.ESSORIMPORTSUCCESS);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.exportBkoDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.BKOEXPORTLABEL,
													handler: function () {
														exportHandlerFn('admin/exportBkoData.json', PSAFS.i18n.text.admin.menu.label.BKOEXPORTLABEL);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.exportEssorDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.ESSORCBAEXPORT,
													handler: function () {
														exportHandlerFn('admin/exportEssorCarBonusApplicationData.json', PSAFS.i18n.text.admin.menu.label.ESSORCBAEXPORT);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.exportEssorDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.ESSORESBEXPORT,
													handler: function () {
														exportHandlerFn('admin/exportEssorSpecialBonusData.json', PSAFS.i18n.text.admin.menu.label.ESSORESBEXPORT);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.exportEssorDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.ESSORASEXPORT,
													handler: function () {
														exportHandlerFn('admin/exportEssorAdvertisingSubsidyInitialPaymentData.json', PSAFS.i18n.text.admin.menu.label.ESSORASEXPORT);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.exportEssorDataPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.ESSORASAPESXPORT,
													handler: function () {
														exportHandlerFn('admin/exportEssorAdvertisingSubsidyAdditionalPaymentData.json', PSAFS.i18n.text.admin.menu.label.ESSORASAPESXPORT);
													}
												});
											}

											if (permissionEnabled === userActionPermissions.viewEssorExportLogListPermissionLevel) {
												importMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.EXTERNALSYSTEMEXPORTLOG,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsExternalSystemLogBrowseTab' });
													}
												});
											}

											if (permissionEnabled === userActionPermissions.validateCustomerContractConditionsPermissionLevel) {
												conditionMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.VALIDATECONTRACTCONDITIONS,
													handler: function () {
														var dlg = PSAFS.view.admin.customer.CustomerContractConditionImportDialog;
														dlg.getViewModel().set('mandantContext', BC.userContext);
														dlg.isValidation = true;
														dlg.show();
													}
												});
											}

											if (permissionEnabled === userActionPermissions.importCustomerContractConditionsPermissionLevel) {
												conditionMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.IMPORTCONTRACTCONDITIONS,
													handler: function () {
														var dlg = PSAFS.view.admin.customer.CustomerContractConditionImportDialog;
														dlg.getViewModel().set('mandantContext', BC.userContext);
														dlg.isValidation = false;
														dlg.show();
													}
												});
											}

											if (permissionEnabled === userActionPermissions.viewCustomerContractConditionsListPermissionLevel) {
												conditionMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.UBERSICHT_KONDITIONSTABELLEN,
													handler: function () {
														PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerContractConditionBrowseTab' });
													}
												});
											}

											if (permissionEnabled === userActionPermissions.splitCustomerContractPeriodsPermissionLevel) {
												conditionMenuItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.admin.menu.label.SPLITCUSTOMERCONTRACTCONDITIONPERIODS,
													handler: function () {
														Ext.create({
															xtype: 'psafsCustomerContractPeriodSplit'
														}).show();
													}
												});
											}

											if (importMenuItems.length) {
												adminItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.IMPORTE___EXPORTE,
													menu: {
														xtype: 'psafsMainSubmenu',
														items: importMenuItems
													}
												});
											}

											if (conditionMenuItems.length) {
												adminItems.push({
													xtype: 'psafsMainSubMenuButton',
													text: PSAFS.i18n.text.KONDITIONSTABELLEN1,
													menu: {
														xtype: 'psafsMainSubmenu',
														items: conditionMenuItems
													}
												});
											}

											if (adminItems.length) {
												menu.add({
													xtype: 'psafsMainMenuButton',
													text: PSAFS.i18n.text.common.menu.label.ADMIN,
													menu: {
														xtype: 'psafsMainSubmenu',
														items: adminItems
													}
												}, tbSeparator);
											}

											Ext.resumeLayouts();
										}
									}
								}
							]
						}
					]
				}
			]
		}
	]
});
