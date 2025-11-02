/**
 * Vb Monitor Ihre Einstufung sub tab view
 *
 * @author solan
 * @since 02-Apr-19
 */
Ext.define('HDSM.view.vbmonitor.detail.einstufung.VbMonitorIhreEinstufungSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmVbMonitorIhreEinstufungSubTab',

	requires: [
		'BC.component.form.CheckBox',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.i18n',
		'HDSM.view.vbmonitor.detail.einstufung.VbMonitorBonusStufeTable',
		'HDSM.view.vbmonitor.detail.einstufung.VbMonitorIhreEinstufungSubTabController',
		'HDSM.view.vbmonitor.detail.einstufung.VbMonitorIhreEinstufungSubTabViewModel',
		'HDSM.view.vbmonitor.detail.einstufung.VbMonitorJvzStufeTable'
	],

	controller: 'hdsmVbMonitorIhreEinstufungSubTabController',
	viewModel: {
		type: 'hdsmVbMonitorIhreEinstufungSubTabViewModel'
	},

	listeners: {
		render: 'onRefresh'
	},

	title: HDSM.i18n.text.IHRE_EINSTUFUNG,

	items: [
		{
			xtype: 'container',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							defaults: {
								padding: 10,
							},
							height: 167,
							items: [
								{
									xtype: 'container',
									margin: '0 0 0 260',
									layout: {
										type: 'vbox',
										align: 'stretch'
									},
									defaults: {
										labelWidth: 140,
										height: 20
									},
									items: [
										{
											xtype: 'bcCheckBox',
											listeners: {
												change: 'onChangeCheckBox'
											},
											boxLabel: HDSM.i18n.text.IST_MESSUNG_EINBLENDEN_FUR
										}
									]
								},
								{
									xtype: 'container',
									reference: 'radioButtonsContainer',
									layout: {
										type: 'vbox',
										align: 'stretch'
									},
									width: 140,
									defaults: {
										labelWidth: 140,
										height: 20
									},
								}
							]
						},
						/* LPTASK solan 03-Apr-19 14:06 JVZ Field Set */
						{
							xtype: 'hdsmVbMonitorJvzStufeTable'
						}
					]
				},

				/* LPTASK solan 03-Apr-19 14:06 Bonus Field Set */
				{
					xtype: 'hdsmVbMonitorBonusStufeTable'
				}
			]
		}

	]
});
