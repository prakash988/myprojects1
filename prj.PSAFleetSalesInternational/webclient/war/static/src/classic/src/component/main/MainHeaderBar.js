/**
 * Main HeaderBar
 *
 * @author bretislav.kindl
 * @since 31.07.2020
 */
Ext.define('PSAFS.component.main.MainHeaderBar', {
		extend: 'Ext.container.Container',
		alias: 'widget.psafsMainHeaderBar',

	requires: [
		'BC.EnumMetadata',
		'BC.component.DialogWindow',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.ResourceUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.menu.Menu',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'Ext.toolbar.Toolbar',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.main.MainHeaderLogo',
		'PSAFS.i18n',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel',
		'PSAFS.modelGen.system.SystemInfoOTOModel',
		'PSAFS.view.common.component.MainSubMenuButton'
	],

	height: 90,
		padding: '0 0 0 15',

		singleton: true,

		cls: 'main-header-bar',

		layout: 'hbox',

		items: [
			{
				xtype: 'container',
				padding: 0,
				layout: 'hbox',
				flex: 1,
				items: [
					{
						xtype: 'container',
						padding: 0,
						layout: 'hbox',
						minWidth: 328,
						margin: '18 0 0 0',
						items: [
							{
								xtype: 'component',
								cls: 'app-header-logo',
							},
							{
								xtype: 'psafsMainHeaderLogo',
								mainHeaderText: 'Fleet Sales',//TODO bind value
								secondaryHeaderText: PSAFS.i18n.text.main.header.SECONDARYHEADERTEXT,
								margin: '4 0 0 0',
								flex: 1,
								height: 60,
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
																	metadata: fSystemInfoOTO.buildDate,
																	format: BC.utils.DateUtils.formats.DATE_TIME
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
							}
						]
					},
					{
						xtype: 'component',
						margin: '6 0 0 0',
						hidden: true,
						bind: {
							html: '{marketName}',
							hidden: '{userSessionInfo.isDealerUser}'
						},
						cls: 'psa-main-logo-info',
						style: 'text-align: center; font-size: 17px',
						flex: 1
					},
					{
						xtype: 'container',
						margin: '10 0 0 40',
						hidden: true,
						bind: {
							hidden: '{!userSessionInfo.isDealerUser}'
						},
						cls: 'psa-main-logo-info',
						style: 'font-size: 17px',
						flex: 1,
						layout: 'vbox',
						defaults: {
							xtype: 'bcDisplayField',
							height: 18
						},
						items: [
							{
								fieldLabel: PSAFS.i18n.text.main.header.displayfield.label.DEALER_COUNTRY,
								bind: {
									value: '<strong>{userSessionInfo.dealerInfo.market.text}</strong>'
								}
							},
							{
								fieldLabel: PSAFS.i18n.text.main.header.displayfield.label.DEALER_NAME,
								bind: {
									value: '<strong>{userSessionInfo.dealerInfo.dealerName}</strong>'
								}
							},
							{
								fieldLabel: PSAFS.i18n.text.main.header.displayfield.label.DEALER_NUMBER,
								bind: {
									value: '<strong>{userSessionInfo.dealerInfo.dealerNumber}</strong>'
								}
							}
						]
					}
				]
			},
			{
				xtype: 'container',
				layout: 'vbox',
				height: 80,
				items: [
			{
				xtype: 'toolbar',
				ui: 'top-toolbar-psa',
				padding: 0,
				defaults: {
					height: 28,
					border: false,
					margin: '0',
					ui: 'top-toolbar-button-psa'
				},
				items: [
					'->',
					{
						xtype: 'button',
						iconCls: 'fa fa-user',
						overCls: null,
						handleMouseEvents: false,
						style: {
							cursor: 'default'
						},
						margin: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] === true
							? '0 1 0 0'
							: '0',
						text: Ext.String.format(
							'{0}: {1}', BC.i18n.text.common.grid.col.user.TITLE,
							BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.displayName.name]
						)
					},
					// '-',
					// {
					// 	xtype: 'button',
					// 	text: PSAFS.i18n.text.common.menu.label.HELP,
					// 	iconCls: 'fa fa-question-circle',
					// 	arrowCls: '',
					// 	listeners: {
					// 		render: function (btn) {
					// 			var manualMenuItems = [],
					// 				userActionPermissions = BC.User.userActionPermissions,
					// 				cPermissionLevel = BC.EnumMetadata.permissionLevel.constants,
					// 				ui = 'psafsTopControlToolbarBtn-psa';
					//
					// 			BC.User.userManualList.forEach(function (item) {
					// 				isMenuEmpty = false;
					// 				manualMenuItems.push({
					// 					xtype: 'psafsMainSubMenuButton',
					// 					textAlign: 'left',
					// 					text: item.userManualType.text,
					// 					ui: ui,
					// 					handler: function () {
					// 						var me = this;
					// 						BC.utils.ResourceUtils.downloadFile(
					// 							{ url: 'system/readUserManual.downmedia' },
					// 							{ manual: item.userManualType },
					// 							true, // download process info,
					// 							undefined,
					// 							{ mandantContext: me.lookupViewModel().get('mandantContext') }
					// 						);
					// 						this.up().hide();
					// 					}
					// 				})
					// 			});
					//
					// 			if (userActionPermissions.generateKamSalesAreaReportPermissionLevel === cPermissionLevel.ENABLED.name) {
					// 				manualMenuItems.push({
					// 					xtype: 'psafsMainSubMenuButton',
					// 					text: PSAFS.i18n.text.common.menu.label.GENERATEKAMSALESAREAREPORT,
					// 					ui: ui,
					// 					handler: function () {
					// 						var me = this;
					// 						BC.utils.ResourceUtils.generateAndDownloadFile({
					// 							tContext: me.up('psafsMain').getViewModel().get('tContext'),
					// 							context: { mandantContext: me.lookupViewModel().get('mandantContext') },
					// 							requestConfig: {
					// 								tContext: me.up('psafsMain').getViewModel().get('tContext'),
					// 								url: 'system/generateKamSalesAreaReport.json',
					// 								params: {}
					// 							}
					// 						}, true);
					//
					// 						this.up().hide();
					// 					}
					// 				});
					// 			}
					//
					// 			btn.setMenu({
					// 				xtype: 'menu',
					// 				cls: 'button-menu-psa',
					// 				items: manualMenuItems
					// 			});
					//
					// 		}
					// 	}
					// },
					{
						xtype: 'tbseparator',
						cls: 'separatorCls'
					},
					{
						xtype: 'button',
						iconCls: 'fa fa-cogs',
						border: false,
						ui: 'top-toolbar-button-psa',
						text: PSAFS.i18n.text.common.menu.label.ROLE,
						hidden: true,
						handler: 'changeUserLoginPossibilities',
						modeBehavior: undefined,
						bind: {
							behavior: '{changeUserRolePermission}'
						}
					},
					{
						xtype: 'tbseparator',
						cls: 'separatorCls',
						bind: {
							behavior: '{changeUserRolePermission}'
						}
					},
					{
						xtype: 'button',
						iconCls: 'psafs-flag-icon-' + BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.language.name].code,
						border: false,
						ui: 'top-toolbar-button-psa',
						text: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.language.name].text,
						hidden: true,
						handler: 'changeUserLanguagePossibilities',
						modeBehavior: undefined,
						bind: {
							behavior: '{changeUserLanguagePermission}'
						}
					},
					{
						xtype: 'tbseparator',
						cls: 'separatorCls',
						bind: {
							behavior: '{changeUserLanguagePermission}'
						}
					},
					{
						xtype: 'button',
						iconCls: 'fa fa-sign-out',
						text: PSAFS.i18n.text.common.menu.text.LOGOUT,
						handler: 'onLogout'
					}
				]
			},
					{
						xtype: 'box',
						cls: 'psafs-app-header-environment-box',
						hidden: Ext.isEmpty(BC.VersionInfo.environment) ? true : false,
						html: BC.VersionInfo.environment
					}
				]
			}
		]
	}
);
