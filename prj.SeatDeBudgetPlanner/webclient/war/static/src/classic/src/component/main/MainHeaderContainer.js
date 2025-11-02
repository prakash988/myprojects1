/**
 * Main HeaderContainer
 *
 * @author vivek.gn
 * @since 7/25/2019
 * @deprecated PDA 07.10.2021  There are shared VWG components
 */
Ext.define('SDBP.component.main.MainHeaderContainer', {
	extend: 'BC.component.main.HeaderContainer',
	alias: 'widget.sdbpMainHeaderContainer',
	requires: [
		'BC.component.Button',
		'BC.component.FormDialogWindow',
		'BC.component.form.ComboBox',
		'BC.data.Store',
		'BC.i18n',
		'Ext.button.Button',
		'Ext.data.proxy.Memory',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.component.main.TopToolbarButton',
		'SDBP.i18n',
		'SDBP.modelGen.system.SystemInfoOTOModel',
		'VWG.component.main.button.ThemeSwitchButton'
	],
	uses: [
		'BC.component.form.FormPanel',
		'BC.component.form.DisplayField',
		'BC.component.DialogWindow'
	],

	config: {
		userName: null
	},

	bind: {
		userName: '{userName}'
	},

	singleton: true,

	defaults: {
		xtype: 'container',
		defaults: {
			xtype: 'box',
			autoEl: 'div'
		}
	},
	items: [
		{
			flex: 1,
			height: 30,
			layout: {
				type: 'hbox',
				align: 'center'
			},
			items: [
				{
					itemId: 'headerLogo',
					cls: 'header-logo',
					style: 'cursor: pointer;',
					width: 77,
					height: 25
				},
				// 	{
				// 	itemId: 'versionInfoDisplay',
				// 	style: 'color: #888; cursor: pointer; font-size: 11px;',
				// 	margin: '0 0 0 5',
				// 	height: 11,
				// 	html: Ext.String.format(
				// 		'{0} ({1})',
				// 		BC.VersionInfo[SDBP.modelGen.system.SystemInfoOTOModel.metadata.applicationVersion.name],
				// 		BC.VersionInfo[SDBP.modelGen.system.SystemInfoOTOModel.metadata.environment.name])
				// },
				{
					flex: 1
				},
				{
					xtype: 'sdbpTopToolbarButton',
					itemId: 'userButton',
					disabled: true,
					height: 28
				},
				{
					xtype: 'box',
					autoEl: 'div',
					cls: 'seat-tb-white-separator',
					width: 1,
					height: 30
				},
				{
					xtype: 'vwgThemeSwitchButton',
					ui: 'vwg-main-header-toolbar-button'
				},
				// {
				// 	xtype: 'sdbpTopToolbarButton',
				// 	text: "THEME",
				// 	height: 28,
				// 	handler: function () {
				// 		let dlg = this.up('sdbpMain').add({
				// 			xtype: 'bcFormDialogWindow',
				// 			modal: true,
				// 			title: 'Change theme',
				// 			resetOnShow: true,
				// 			closable: false,
				// 			width: 350,
				// 			closeAction: 'hide',
				// 			form: {
				// 				xtype: 'bcFormPanel',
				// 				markEditableFields: true,
				// 				buttons: [
				// 					BC.component.Button.createButtonOk({
				// 							formBind: true,
				// 							handler: function (cmp) {
				// 								const combo = cmp.up('bcFormDialogWindow').down('bcComboBox'),
				// 									comboValue = combo.getValue();
				//
				// 								switch (comboValue) {
				// 									case SDBP.EnumMetadata.session.Theme.constants.CUPRA.itemCode:
				// 										window.location.href = window.location.pathname + '?PROFILE=CUPRA';
				// 										break;
				// 									case SDBP.EnumMetadata.session.Theme.constants.SEAT.itemCode:
				// 										window.location.href = window.location.pathname + '?PROFILE=SEAT';
				// 										break;
				// 									case SDBP.EnumMetadata.session.Theme.constants.AUDI.itemCode:
				// 										window.location.href = window.location.pathname + '?PROFILE=AUDI';
				// 										break;
				// 									case SDBP.EnumMetadata.session.Theme.constants.SEAT_CUPRA.itemCode:
				// 										window.location.href = window.location.pathname + '?PROFILE=SEAT_CUPRA';
				// 										break;
				// 								}
				// 							}
				// 						}
				// 					),
				// 					'->',
				// 					BC.component.Button.createButtonClose(function () {
				// 						dlg.hide();
				// 						dlg.destroy();
				// 					})
				// 				],
				// 				items: [
				// 					{
				// 						xtype: 'bcComboBox',
				// 						fieldLabel: "Theme",
				// 						allowBlank: false,
				// 						editable: false,
				// 						displayField: 'name',
				// 						valueField: 'id',
				// 						store: {
				// 							type: 'bcStore',
				// 							proxy: 'memory',
				// 							field: ['id', 'name'],
				// 							data: [
				// 								{
				// 									'id': SDBP.EnumMetadata.session.Theme.constants.CUPRA.itemCode,
				// 									'name': SDBP.EnumMetadata.session.Theme.constants.CUPRA.name
				// 								},
				// 								{
				// 									'id': SDBP.EnumMetadata.session.Theme.constants.SEAT.itemCode,
				// 									'name': SDBP.EnumMetadata.session.Theme.constants.SEAT.name
				// 								},
				// 								{
				// 									'id': SDBP.EnumMetadata.session.Theme.constants.AUDI.itemCode,
				// 									'name': SDBP.EnumMetadata.session.Theme.constants.AUDI.name
				// 								},
				// 								{
				// 									'id': SDBP.EnumMetadata.session.Theme.constants.SEAT_CUPRA.itemCode,
				// 									'name': SDBP.EnumMetadata.session.Theme.constants.SEAT_CUPRA.name
				// 								}
				// 							],
				// 						}
				// 					}
				// 				],
				//
				// 			}
				// 		});
				// 		dlg.show();
				// 	}
				// },
				{
					xtype: 'box',
					autoEl: 'div',
					cls: 'seat-tb-white-separator',
					width: 1,
					height: 30
				},
				{
					xtype: 'sdbpTopToolbarButton',
					xtype: 'button',
					ui:'vwg-main-header-toolbar-button',
					text: SDBP.i18n.text.HILFE,
					height: 28,
					handler: function () {
						//TODO Document download handler
					}
				},
				{
					xtype: 'box',
					autoEl: 'div',
					cls: 'seat-tb-white-separator',
					width: 1,
					height: 30
				},
				{
					xtype: 'sdbpTopToolbarButton',
					text: SDBP.i18n.text.ABMELDEN,
					height: 28,
					handler: 'onLogout'
				}
			]
		},
		{
			height: 60,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'component',
					//style: 'cursor: pointer; background-color: red',
					width: 10,
					height: 25
				},
				{
					xtype: 'component',
					cls: 'header-main-logo',
					// margin: '10 40 10 10',
					width: 160,
					height: 60,
					// html: '<svg data-name="SEAT Logo" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 454.25 102.31"><title>SEAT Logo</title><path d="M209.93,48.23,169.6,44.9c-3.33-.26-3.92-1.42-3.92-3.43,0-1.85,1-2.91,3.55-2.91h49.85V30.68H168c-7.31,0-12.27,2.8-12.27,10.94s3.75,11,12.05,11.63l40.44,3.39c3.12.26,4,1.31,4,3.54s-1,3.43-3.7,3.43H157.71v8h51.64c8.88,0,12.79-3.54,12.79-11.94C222.14,52,218.59,49,209.93,48.23ZM0,57,83.65,71.23c-1.72,2.68-5.1,3.37-7.61,3.37-3.22,0-15.31-.15-20-.15-18.52,0-41.23-.73-56-1.73.18,3.7.72,14.87,1,18.66.37,5.66.55,6.74,2,7.71.65.44,1.91,1.07,5.22,1.3,31.88,2.23,57.32,2.42,82.3,1.06,10.79-.59,15.3-1.41,19.18-4.84,2.8-2.5,4.23-6.63,4.47-13.43.19-5.67.44-15.57.52-18.68L0,43.14ZM36.09,26.18c1.74-.22,16.37-.48,32.63-.32s34.91,1.12,45.91,1.69c-.23-4.75-.67-13.39-.88-16.62-.38-5.66-.56-6.74-2-7.71-.66-.45-1.91-1.07-5.23-1.3C74.68-.31,49.25-.5,24.26.86,13.48,1.44,9,2.26,5.09,5.7,2.28,8.19.85,12.33.62,19.13.44,24.44.2,33.45.11,37.14L114.79,57V44.66L30.43,29C30.91,28.29,32.54,26.63,36.09,26.18Zm200,31.35c0,9.2,5,14.06,15.86,14.06h47.69v-8H254.49c-6.35,0-7.51-2.06-7.51-7.77V54.52h50.54V46.7H247v-8h52.66v-8H236.09ZM392.51,30.68v8h25.43V71.59h10.83V38.67h25.48v-8Zm-76.12,15v26h10.84V59.65h41.18V71.59h10.83V30.68H332.19C321.36,30.68,316.39,36.44,316.39,45.64Zm52-7V51.61H327.23V48c0-5.6.89-9.35,7.5-9.35Z"></path></svg>'
				},
				{
					xtype: 'component',
					style: 'cursor: pointer; font-size: 30px;',
					padding: 15,
					width: 310,
					height: 30,
					html: 'Budgetplanner 6.0'
				},
				{
					itemId: 'versionInfoDisplay',
					style: 'color: #888; cursor: pointer; font-size: 11px;',
					padding: 20,
					height: 20,
					html: Ext.String.format(
						'{0} ({1})',
						BC.VersionInfo[SDBP.modelGen.system.SystemInfoOTOModel.metadata.applicationVersion.name],
						BC.VersionInfo[SDBP.modelGen.system.SystemInfoOTOModel.metadata.environment.name])
				},
				{
					cls: 'header-banner',
					width: 720
				},
				{
					flex: 1,
					cls: 'header-flex'
				},
				{
					cls: 'header-text',
					width: 200
				}
			]
		}],
	initComponent: function () {

		this.callParent(arguments);

		var me = this,
			infoDialog,
			onRender = function (cmp) {
				cmp.getEl().on('click', function () {
					if (!infoDialog) {
						infoDialog = me.createSystemInfoDialog();
					}
					infoDialog.down('bcFormPanel').setValues(BC.VersionInfo);
					infoDialog.show();
				});
			};

		me.down('#headerLogo').on('render', onRender);
		me.down('#versionInfoDisplay').on('render', onRender);
	},

	updateUserName: function (userName) {
		this.down('#userButton').setText(BC.i18n.text.common.tip.user.TEXT + ': ' + userName);
	},

	createSystemInfoDialog: function () {

		var fSystemInfoOTO = SDBP.modelGen.system.SystemInfoOTOModel.metadata,
			dialog = Ext.widget({
				xtype: 'bcDialogWindow',
				modal: true,
				title: 'System info',
				closable: false,
				closeAction: 'hide',
				items: [{
					xtype: 'bcFormPanel',
					bodyStyle: 'background-color: #f1f1f1;',
					defaults: {
						xtype: 'bcDisplayField',
						height: 20
					},
					items: [{
						fieldLabel: 'Version number',
						metadata: fSystemInfoOTO.applicationVersion
					}, {
						fieldLabel: 'Environment',
						metadata: fSystemInfoOTO.environment
					}, {
						fieldLabel: 'Build number',
						metadata: fSystemInfoOTO.buildVersion
					}, {
						fieldLabel: 'Build date',
						metadata: fSystemInfoOTO.buildDate
					}],
					buttons: [
						BC.component.Button.createButtonClose(function () {
							dialog.hide();
						})
					]
				}]
			});

		return dialog;
	}

});
