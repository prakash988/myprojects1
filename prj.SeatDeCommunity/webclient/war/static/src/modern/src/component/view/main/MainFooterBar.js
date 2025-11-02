/**
 * MainFooterContainer
 *
 * @author Sreeraj Rajappan
 * @since 14-11-2018
 */
Ext.define('SDSC.component.view.main.MainFooterBar', {
	extend: 'Ext.Toolbar',
	alias: 'widget.sdscMainFooterBar',

	requires: [
		'BC.component.DialogWindow',
		'BC.i18n',
		'Ext.field.Display',
		'Ext.form.Panel',
		'SDSC.i18n',
		'SDSC.modelGen.system.SystemInfoOTOModel'
	],

	shadow: false,
	dock: 'bottom',
	items: [
		{
			xtype: 'button',
			cls: 'footer-link',
			text: Ext.String.format(
				'{0} ({1})',
				BC.VersionInfo[SDSC.modelGen.system.SystemInfoOTOModel.metadata.applicationVersion.name],
				BC.VersionInfo[SDSC.modelGen.system.SystemInfoOTOModel.metadata.environment.name]
			),
			handler: function () {
				var fSystemInfoOTO = SDSC.modelGen.system.SystemInfoOTOModel.metadata,
					infoDialog;
				if (!infoDialog) {
					infoDialog = Ext.widget({
						xtype: 'bcDialogWindow',
						modal: true,
						title: SDSC.i18n.text.SYSTEM_INFO,
						closable: false,
						resizable: false,
						width: 280,
						closeAction: 'hide',
						items: [{
							xtype: 'formpanel',
							defaults: {
								xtype: 'displayfield',
								labelAlign: 'left',
								labelWidth: 105
							},
							items: [{
								label: SDSC.i18n.text.VERSION_NUMBER + ':',
								name: fSystemInfoOTO.applicationVersion.name
							}, {
								label: SDSC.i18n.text.ENVIRONMENT + ':',
								name: fSystemInfoOTO.environment.name
							}, {
								label: SDSC.i18n.text.BUILD_NUMBER + ':',
								name: fSystemInfoOTO.buildVersion.name
							}, {
								label: SDSC.i18n.text.BUILD_DATE + ':',
								name: fSystemInfoOTO.buildDate.name
							}],
							buttons: [
								{
									ui: 'action round',
									text: BC.i18n.text.common.btn.close.LABEL,
									handler: function () {
										infoDialog.hide();
									}
								}
							]
						}]
					});
				}
				infoDialog.down('formpanel').setValues(BC.VersionInfo);
				infoDialog.show();
			}
		}
	]
});
