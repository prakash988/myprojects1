/**
 * CustomerPersonInterestSubTab
 *
 * @author Sreeraj Rajappan
 * @since 30-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonInterestSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerPersonInterestSubTab',

	requires: [
		'BC.component.form.CheckBox', //required here
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.view.common.partner.CustomerPersonInterestSubTabController',
		'PSAFS.view.common.partner.CustomerPersonInterestSubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerPersonInterestSubTabViewModel' },
	controller: 'psafsCustomerPersonInterestSubTabController',

	title: PSAFS.i18n.text.customer.title.INTEREST,

	closable: false,
	modeHolder: true,
	bind: {
		mode: '{dialogMode}'
	},

	listeners: {
		render: 'onRefresh'
	},

	layout: 'fit',
	padding: 10,

    items: [
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			reference: 'customerInterestGroupContainer',
			items: []
		}
    ]
});