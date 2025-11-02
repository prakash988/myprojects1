/**
 * This class is the controller for the main view for the application. It is specified as
 * the "controller" of the Main view class.
 */
Ext.define('PSAFS.view.main.MainController', {
	extend: 'Ext.app.ViewController',

	alias: 'controller.psafsMainController',

	requires: [
		'BC.component.DialogWindow',
		'BC.component.FormDialogWindow', //used for: systemMessageCode === 'COOKIES_2018'
		'BC.component.form.CheckBox',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'Ext.toolbar.Fill',
		'PSAFS.AppUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel'
	],

	uses: [
		'BC.utils.RequestUtils'
	],

	onRender: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			sessionMessageContainer = v.lookupReference('sessionMessageContainer');

		BC.utils.RequestUtils
			.ajax({
				url: 'login/readUserSessionInfo.json'
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type{PSAFS.session.UserSessionInfoOTO} data
					 */
					var data = result.data;
					var systemMessageData = data.systemMessage;

					vm.set('changeUserRolePermissionLevel', data.userActionPermissions.changeUserRolePermissionLevel);
					vm.set('changeUserPasswordPermissionLevel', data.userActionPermissions.changeUserPasswordPermissionLevel);

					if (!Ext.isEmpty(systemMessageData)) {

						var systemMessageCode = systemMessageData.systemMessageCode,
							systemMessageId = systemMessageData.systemMessageId,
							systemMessageType = systemMessageData.systemMessageType,
							userContext = vm.get('mandantContext');

						if (systemMessageCode === 'COOKIES_2018') {

							var btn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {
									dlg.hide();
								}
							});

							var dlg = Ext.create('BC.component.FormDialogWindow', {
								autoScroll: true,
								title: PSAFS.i18n.text.common.message.html.COOKIE_POLICY,
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: true,
								resizable: false,
								modal: true,
								maxHeight: 630,
								width: 780,
								items: [
									{
										xtype: 'panel',
										items: [
											{
												xtype: 'box',
												padding: '0 10 10 10',
												html: PSAFS.i18n.text.common.message.html.COOKIE_POLICY_TEXT
											}
										]
									}
								],
								fbar: [btn]
							});

							var cfg = {
								xtype: 'container',
								minHeight: 35,
								padding: '5 20 5 10',
								style: {
									background: '#D7D7D7'
								},
								layout: {
									type: 'hbox',
									align: 'middle'
								},
								items: [
									{
										xtype: 'box',
										html: PSAFS.i18n.keys.common.message.html.COOKIE_MESSAGE.getText(PSAFS.AppUtils.mandantLocale(BC.User.mandantContext))
									},
									{
										xtype: 'box',
										margin: '0 0 0 3',
										html: '<a href="#">' + PSAFS.i18n.text.common.message.html.COOKIE_POLICY + '</a>',
										listeners: {
											afterrender: function (c) {
												c.getEl().on({
													click: function () {
														dlg.show();
													}
												});
											}
										}
									},
									{
										xtype: 'tbfill'
									},
									PSAFS.component.Button.createButton({
										text: PSAFS.i18n.text.common.message.button.ACCEPT_COOKIE,
										handler: function () {

											BC.utils.RequestUtils
												.ajax({
													url: 'system/confirmSystemMessage.json',
													params: {
														userContext: userContext,
														systemMessageId: systemMessageId
													},
													context: {
														mandantContext: userContext
													}
												})
												.then(function (result) {
													if (result.success) {
														sessionMessageContainer.removeAll();
													}
												})
												.done();
										}
									})
								]
							};

							sessionMessageContainer.add(cfg);
						} else if (systemMessageCode === "WELCOME_2018" && systemMessageType === PSAFS.EnumMetadata.system.SystemMessageType.constants.DIALOG.name) {

							var dlgBtn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {

									systemDlg.setLoading(true);

									BC.utils.RequestUtils
										.ajax({
											url: 'system/confirmSystemMessage.json',
											params: {
												userContext: userContext,
												systemMessageId: systemMessageId
											},
											context: {
												mandantContext: userContext
											}
										})
										.then(function (result) {
											if (result.success) {
												//systemDlg.hide();
											}
											systemDlg.setLoading(false);
										})
										.done();

									systemDlg.hide();
								}
							});

							var systemDlg = Ext.create('BC.component.FormDialogWindow', {
								autoScroll: true,
								header: false,
								layout: {
									type: 'vbox',
									align: 'top'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: false,
								resizable: false,
								modal: true,
								maxHeight: 630,
								width: 680,
								items: [
									{
										xtype: 'panel',
										items: [
											{
												xtype: 'box',
												padding: '0 10 10 10',
												html: PSAFS.i18n.text.common.message.html.WELCOME_2018
											}
										]
									}
								],
								fbar: [dlgBtn]
							});

							systemDlg.show();
						} else if (systemMessageCode === "CBA_2019" && systemMessageType === PSAFS.EnumMetadata.system.SystemMessageType.constants.DIALOG.name) {

							var dlgBtn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {

									if (systemDlg.down('bcCheckBox').checked) {
										systemDlg.setLoading(true);
										BC.utils.RequestUtils
											.ajax({
												url: 'system/confirmSystemMessage.json',
												params: {
													userContext: userContext,
													systemMessageId: systemMessageId
												},
												context: {
													mandantContext: userContext
												}
											})
											.then(function (result) {
												if (result.success) {
													systemDlg.hide();
												}
												systemDlg.setLoading(false);
											})
											.done();

										systemDlg.hide();
									} else {
										systemDlg.hide();
									}
								}
							});

							var systemDlg = Ext.create('BC.component.DialogWindow', {
								autoScroll: true,
								header: false,
								layout: {
									type: 'vbox',
									align: 'top'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: false,
								resizable: false,
								modal: true,
								height: 400,
								alwaysOnTop: true,
								width: 840,
								items: [
									{
										xtype: 'panel',
										items: [
											{
												xtype: 'box',
												padding: '10 0 10 14',
												width: 826,
												html: PSAFS.i18n.text.common.message.html.CBA_2019
											}
										]
									},
									{
										flex: 1
									},
									{
										xtype: 'bcCheckBox',
										boxLabel: PSAFS.i18n.text.DIE_NACHRICHT_HABE_ICH_ZUR_KENNTNIS_GENOMMEN_,
										padding: '0 0 0 14'
									}
								],
								fbar: [dlgBtn]
							});

							systemDlg.show();
						} else if (systemMessageCode === "DIALOG_1_2019" && systemMessageType === PSAFS.EnumMetadata.system.SystemMessageType.constants.DIALOG.name) {

							var dlgBtn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {

									if (systemDlg.down('bcCheckBox').checked) {
										systemDlg.setLoading(true);
										BC.utils.RequestUtils
											.ajax({
												url: 'system/confirmSystemMessage.json',
												params: {
													userContext: userContext,
													systemMessageId: systemMessageId
												},
												context: {
													mandantContext: userContext
												}
											})
											.then(function (result) {
												if (result.success) {
													systemDlg.hide();
												}
												systemDlg.setLoading(false);
											})
											.done();

										systemDlg.hide();
									} else {
										systemDlg.hide();
									}
								}
							});

							var systemDlg = Ext.create('BC.component.DialogWindow', {
								autoScroll: true,
								header: false,
								layout: {
									type: 'vbox',
									align: 'top'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: false,
								resizable: false,
								modal: true,
								height: 280,
								alwaysOnTop: true,
								width: 840,
								items: [
									{
										xtype: 'panel',
										items: [
											{
												xtype: 'box',
												padding: '10 0 10 14',
												width: 826,
												html: PSAFS.i18n.text.COMMON_MESSAGE_HTML_DIALOG_1_2019
											}
										]
									},
									{
										flex: 1
									},
									{
										xtype: 'bcCheckBox',
										boxLabel: PSAFS.i18n.text.DIE_NACHRICHT_HABE_ICH_ZUR_KENNTNIS_GENOMMEN_,
										padding: '0 0 0 14'
									}
								],
								fbar: [dlgBtn]
							});

							systemDlg.show();
						} else if (systemMessageCode === "CBA_2_2019" && systemMessageType === PSAFS.EnumMetadata.system.SystemMessageType.constants.DIALOG.name) {

							var dlgBtn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {

									if (systemDlg.down('bcCheckBox').checked) {
										systemDlg.setLoading(true);
										BC.utils.RequestUtils
											.ajax({
												url: 'system/confirmSystemMessage.json',
												params: {
													userContext: userContext,
													systemMessageId: systemMessageId
												},
												context: {
													mandantContext: userContext
												}
											})
											.then(function (result) {
												if (result.success) {
													systemDlg.hide();
												}
												systemDlg.setLoading(false);
											})
											.done();

										systemDlg.hide();
									} else {
										systemDlg.hide();
									}
								}
							});

							var getSystemMessageHtml = function () {
								var fileName = (userContext === 'P')
									? 'Optimierung Praemienprozess_PEU2019-04-12.pdf'
									: (userContext === 'C')
										? 'Optimierung Praemienprozess_CIT2019-04-12.pdf'
										: 'Optimierung Praemienprozess_DS_2019-04-12.pdf';

								var fileNameLabel = (userContext === 'P')
									? 'Optimierung Prämienprozess_PEU2019-04-12.pdf'
									: (userContext === 'C')
										? 'Optimierung Prämienprozess_CIT2019-04-12.pdf'
										: 'Optimierung Prämienprozess_DS_2019-04-12.pdf';

								return Ext.String.format(PSAFS.i18n.text.common.message.html.CBA_2_2019, '<a href="static/systemMessage/CBA_2_2019/' + fileName + '" download>' + fileNameLabel + '</a>');
							};

							var systemDlg = Ext.create('BC.component.DialogWindow', {
								autoScroll: true,
								header: false,
								layout: {
									type: 'vbox',
									align: 'top'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: false,
								resizable: false,
								modal: true,
								height: 260,
								alwaysOnTop: true,
								width: 840,
								items: [
									{
										xtype: 'panel',
										items: [
											{
												xtype: 'box',
												padding: '10 0 10 14',
												width: 826,
												html: getSystemMessageHtml()
											}
										]
									},
									{
										flex: 1
									},
									{
										xtype: 'bcCheckBox',
										boxLabel: PSAFS.i18n.text.DIE_NACHRICHT_HABE_ICH_ZUR_KENNTNIS_GENOMMEN_,
										padding: '0 0 0 14'
									}
								],
								fbar: [dlgBtn]
							});

							systemDlg.show();
						} else if (systemMessageCode === "CBA_3_2019" && systemMessageType === PSAFS.EnumMetadata.system.SystemMessageType.constants.DIALOG.name) {
							var dlgBtn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {
									if (systemDlg.down('bcCheckBox').checked) {
										systemDlg.setLoading(true);
										BC.utils.RequestUtils
											.ajax({
												url: 'system/confirmSystemMessage.json',
												params: {
													userContext: userContext,
													systemMessageId: systemMessageId
												},
												context: {
													mandantContext: userContext
												}
											})
											.then(function (result) {
												if (result.success) {
													systemDlg.hide();
												}
												systemDlg.setLoading(false);
											})
											.done();

										systemDlg.hide();
									} else {
										systemDlg.hide();
									}
								}
							});

							var systemDlg = Ext.create('BC.component.DialogWindow', {
								autoScroll: true,
								header: false,
								layout: {
									type: 'vbox',
									align: 'top'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: false,
								resizable: false,
								modal: true,
								height: 395,
								alwaysOnTop: true,
								width: 560,
								items: [
									{
										xtype: 'panel',
										items: [
											{
												xtype: 'box',
												padding: '10 0 10 14',
												html: PSAFS.i18n.text.common.message.html.CBA_3_2019
											}
										]
									},
									{
										flex: 1
									},
									{
										xtype: 'bcCheckBox',
										boxLabel: PSAFS.i18n.text.DIE_NACHRICHT_HABE_ICH_ZUR_KENNTNIS_GENOMMEN_,
										padding: '0 0 0 14'
									}
								],
								fbar: [dlgBtn]
							});

							systemDlg.show();
						} else if (systemMessageCode === "DEALER_ACCESS_1_2023" && systemMessageType === PSAFS.EnumMetadata.system.SystemMessageType.constants.DIALOG.name) {
							var dlgBtn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {
									if (systemDlg.down('bcCheckBox').checked) {
										systemDlg.setLoading(true);
										BC.utils.RequestUtils
											.ajax({
												url: 'system/confirmSystemMessage.json',
												params: {
													userContext: userContext,
													systemMessageId: systemMessageId
												},
												context: {
													mandantContext: userContext
												}
											})
											.then(function (result) {
												if (result.success) {
													systemDlg.hide();
												}
												systemDlg.setLoading(false);
											})
											.done();

										systemDlg.hide();
									} else {
										systemDlg.hide();
									}
								}
							});

							var systemDlg = Ext.create('BC.component.DialogWindow', {
								autoScroll: true,
								header: false,
								layout: {
									type: 'vbox',
									align: 'top'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: false,
								resizable: false,
								modal: true,
								height: 260,
								alwaysOnTop: true,
								width: 660,
								items: [
									{
										xtype: 'panel',
										width: '100%',
										items: [
											{
												xtype: 'box',
												padding: '10 0 10 14',
												html: PSAFS.i18n.text.common.message.html.DEALER_ACCESS_1_2023
											}
										]
									},
									{
										flex: 1
									},
									{
										xtype: 'bcCheckBox',
										boxLabel: PSAFS.i18n.text.DIE_NACHRICHT_HABE_ICH_ZUR_KENNTNIS_GENOMMEN_,
										padding: '0 0 0 14'
									}
								],
								fbar: [dlgBtn]
							});

							systemDlg.show();
						} else if (systemMessageCode === "DEALER_ACCESS_2_2023" && systemMessageType === PSAFS.EnumMetadata.system.SystemMessageType.constants.DIALOG.name) {
							var dlgBtn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {
									if (systemDlg.down('bcCheckBox').checked) {
										systemDlg.setLoading(true);
										BC.utils.RequestUtils
											.ajax({
												url: 'system/confirmSystemMessage.json',
												params: {
													userContext: userContext,
													systemMessageId: systemMessageId
												},
												context: {
													mandantContext: userContext
												}
											})
											.then(function (result) {
												if (result.success) {
													systemDlg.hide();
												}
												systemDlg.setLoading(false);
											})
											.done();

										systemDlg.hide();
									} else {
										systemDlg.hide();
									}
								}
							});

							var systemDlg = Ext.create('BC.component.DialogWindow', {
								autoScroll: true,
								header: false,
								layout: {
									type: 'vbox',
									align: 'top'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: false,
								resizable: false,
								modal: true,
								height: 240,
								alwaysOnTop: true,
								width: 660,
								items: [
									{
										xtype: 'panel',
										width: '100%',
										items: [
											{
												xtype: 'box',
												padding: '10 0 10 14',
												html: PSAFS.i18n.text.common.message.html.DEALER_ACCESS_2_2023
											}
										]
									},
									{
										flex: 1
									},
									{
										xtype: 'bcCheckBox',
										boxLabel: PSAFS.i18n.text.DIE_NACHRICHT_HABE_ICH_ZUR_KENNTNIS_GENOMMEN_,
										padding: '0 0 0 14'
									}
								],
								fbar: [dlgBtn]
							});

							systemDlg.show();
						}else if (systemMessageCode === "DEALER_ACCESS_3_2023" && systemMessageType === PSAFS.EnumMetadata.system.SystemMessageType.constants.DIALOG.name) {
							var dlgBtn = PSAFS.component.Button.createButtonOk({
								highlight: true,
								handler: function () {
									if (systemDlg.down('bcCheckBox').checked) {
										systemDlg.setLoading(true);
										BC.utils.RequestUtils
											.ajax({
												url: 'system/confirmSystemMessage.json',
												params: {
													userContext: userContext,
													systemMessageId: systemMessageId
												},
												context: {
													mandantContext: userContext
												}
											})
											.then(function (result) {
												if (result.success) {
													systemDlg.hide();
												}
												systemDlg.setLoading(false);
											})
											.done();

										systemDlg.hide();
									} else {
										systemDlg.hide();
									}
								}
							});

							var systemDlg = Ext.create('BC.component.DialogWindow', {
								autoScroll: true,
								header: false,
								layout: {
									type: 'vbox',
									align: 'top'
								},
								closeAction: 'hide',
								frame: false,
								border: false,
								closable: false,
								resizable: false,
								modal: true,
								height: 350,
								alwaysOnTop: true,
								width: 660,
								items: [
									{
										xtype: 'panel',
										width: '100%',
										items: [
											{
												xtype: 'box',
												padding: '10 0 10 14',
												html: PSAFS.i18n.text.common.message.html.DEALER_ACCESS_3_2023
											}
										]
									},
									{
										flex: 1
									},
									{
										xtype: 'bcCheckBox',
										boxLabel: PSAFS.i18n.text.DIE_NACHRICHT_HABE_ICH_ZUR_KENNTNIS_GENOMMEN_,
										padding: '0 0 0 14'
									}
								],
								fbar: [dlgBtn]
							});

							systemDlg.show();
						}
					}
				}
			})
			.done();
	},

	/**
	 * Change user context by clicking on 'Role' top toolbar button
	 */
	changeUserLoginPossibilities: function () {
		this.getView().getUserRoleDialog().show();
	},

	resolveLocalizedStringForCustomerNumber: function (mandant) {

		var locString;

		switch (mandant) {
			case "PEUGEOT" :
				locString = 'BK-Nr.';
				break;
			case "CITROEN" :
				locString = 'RA/LA-Nr.';
				break;
			default :
				locString = 'Business customer number';
				break;
		}

		return locString;
	},

	onChangePassword: function () {
		this.getView().getSystemUserPasswordDialog().show();
	},

	onLogout: function () {

		var me = this,
			mUserSessionInfoOTO = PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata;

		BC.Msg.confirm(PSAFS.i18n.text.main.logout.TITLE, PSAFS.i18n.text.main.logout.MSG, function (btn) {

				if (btn === 'yes') {

					// logout user
					me.logoutFromApplication();

					// FF does not allow to close user windows even using the following hack. Only logout takes place then.
					if (!Ext.isGecko
						&& (BC.User[mUserSessionInfoOTO.isDealerUser.name] === true || BC.User[mUserSessionInfoOTO.isDealerUser.name] === "true")) {

						// The window can be closed by JS only if it has been opened by JS...
						window.open('', '_self', '');
						window.close();
					}
				}
			}
		);
	},

	logoutFromApplication: function () {
		var v = this.getView();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'login/logout.json',
				method: 'GET'
			})
			.then(function (result) {
				if (result.success) {
					location.reload();
				}
			})
			.done();
	}
});
