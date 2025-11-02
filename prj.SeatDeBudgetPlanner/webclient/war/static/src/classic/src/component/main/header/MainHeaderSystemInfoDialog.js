/**
 * Main Header System Info Dialog
 *
 * @author petr.darbujan
 * @since 06.10.2021
 */
Ext.define('SDBP.component.main.header.MainHeaderSystemInfoDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpMainHeaderSystemInfoDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'SDBP.modelGen.system.SystemInfoOTOModel'
	],

	padding: 0,

	// config: {
	// 	systemInfo: null
	// },

	title: 'System info',
	modal: true,
	closable: false,
	closeAction: 'hide',
	//width: 300,
	items: [{
		xtype: 'bcFormPanel',
		//bodyStyle: 'background-color: #f1f1f1;',
		defaults: {
			xtype: 'bcDisplayField',
			labelWidth: 120,
			height: 20
		},
		items: [
			{
				fieldLabel: 'Version number',
				value: BC.VersionInfo.applicationVersion
				//metadata: SDBP.modelGen.system.SystemInfoOTOModel.metadata.applicationVersion
			},
			{
				fieldLabel: 'Environment',
				value: BC.VersionInfo.environment
				//metadata: SDBP.modelGen.system.SystemInfoOTOModel.metadata.environment
			},
			{
				fieldLabel: 'Build number',
				value: BC.VersionInfo.buildVersion
				//metadata: SDBP.modelGen.system.SystemInfoOTOModel.metadata.buildVersion
			},
			{
				fieldLabel: 'Build date',
				value: BC.VersionInfo.buildDate
				//metadata: SDBP.modelGen.system.SystemInfoOTOModel.metadata.buildDate
			}
		],
		buttons: [
			BC.component.Button.createButtonClose(function (button) {
				button.up('bcDialogWindow').hide();
			})
		]
	}],

	// updateSystemInfo: function (newSystemInfo) {
	// 	if (this.rendered) {
	// 		this.down('form').setValues(newSystemInfo);
	// 	} else {
	// 		var me = this;
	// 		this.on(
	// 			'render',
	// 			function () {
	// 				me.down('form').setValues(newSystemInfo);
	// 			}
	// 		);
	// 	}
	// }
});