/**
 * Customer car bonus sub tab
 *
 * @author adam.dressler
 * @since 14.02.2018
 */
Ext.define('PSAFS.view.carbonus.CustomerCarBonusBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerCarBonusBrowseTab',

	requires: [
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.carbonus.CarBonusBrowseTabTabController',
		'PSAFS.view.carbonus.CarBonusBrowseTabViewModel',
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusGrid'
	],

	viewModel: { type: 'psafsCarBonusBrowseTabViewModel' },
	controller: 'psafsCarBonusBrowseTabTabController',

	layout: 'fit',

	title: PSAFS.i18n.text.car.title.CARBONUSAPPLICATIONS,

	listeners: {
		activate: 'onActivateRefresh'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			modeBehavior: undefined,
			disabled: true,
			bind: {
				disabled: '{!customerCarBonusSelection}'
			}
		})
	],

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	items: [
		{
			xtype: 'psafsCustomerCarBonusGrid',
			gridConfig: 'later',
			bind: {
				store: '{customerCarBonusStore}',
				selection: '{customerCarBonusSelection}',
				gridConfig: '{gridConfigCode}'
			},
			listeners: {
				itemdblclick: 'onBtnDetail'
			}
		}
	]
});