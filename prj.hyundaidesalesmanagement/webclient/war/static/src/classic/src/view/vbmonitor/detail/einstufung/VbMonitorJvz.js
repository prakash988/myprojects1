/**
 * info of jvz data
 *
 * @author solan
 * @since 21-Aug-19
 */
Ext.define('HDSM.view.vbmonitor.detail.einstufung.VbMonitorJvz', {
	extend: 'BC.component.form.FormPanel',
	alias: 'widget.hdsmVbMonitorJvz',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.i18n',
		'HDSM.modelGen.vbmonitor.VbMonitorOTOModel'
	],

	bindToRecord: 'einstufungData',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	width: 240,
	defaults: {
		xtype: 'bcDisplayField',
		labelWidth: 130,
		height: 15
	},
	items: [
		{
			xtype: 'bcDisplayField',
			fieldLabel: HDSM.i18n.text.JVZ_VORSCHLAG,
			metadata: HDSM.modelGen.vbmonitor.VbMonitorOTOModel.metadata.jvzVorschlag
		},
		{
			xtype: 'bcDisplayField',
			fieldLabel: HDSM.i18n.text.JVZ_VEREINBART,
			metadata: HDSM.modelGen.vbmonitor.VbMonitorOTOModel.metadata.jvzVereinbart
		},
		{
			xtype: 'container',
			width: 240,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			height: 18,
			items: [
				{
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.SICHERHEITSSTUFE,
					labelWidth: 130,
					height: 17,
					excludeForm: true
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'middle'
					},
					height: 16,
					width: 32,
					excludeForm: true,
					bind: {
						userCls: '{sicherheitsstufeCls}'
					}
				}
			]
		}

	]
});