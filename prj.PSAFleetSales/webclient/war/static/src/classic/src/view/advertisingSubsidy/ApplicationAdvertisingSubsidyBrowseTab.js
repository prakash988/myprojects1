/**
 *
 * @author adam.dressler
 * @since 03.04.2019
 */
Ext.define('PSAFS.view.advertisingSubsidy.ApplicationAdvertisingSubsidyBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsApplicationAdvertisingSubsidyBrowseTab',

	requires: [
		'PSAFS.i18n',
		'PSAFS.view.advertisingSubsidy.ApplicationAdvertisingSubsidyBrowseTabController',
		'PSAFS.view.advertisingSubsidy.ApplicationAdvertisingSubsidyBrowseTabViewModel',
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.customer.advertisingSubsidy.utils.ApplicationAdvertisingSubsidyGrid'
	],

	title: PSAFS.i18n.text.car.title.APPLICATIONADVERTISINGSUBSIDY,

	viewModel: {
		type: 'psafsApplicationAdvertisingSubsidyBrowseTabViewModel'
	},

	controller: 'psafsApplicationAdvertisingSubsidyBrowseTabController',

	listeners: {
		activate: 'onActivateRefresh'
	},

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	items: [
		{
			xtype: 'psafsApplicationAdvertisingSubsidyGrid',
			gridConfig: 'later',
			bind: {
				store: '{applicationAdvertisingSubsidyStore}',
				gridConfig: '{gridConfig}',
				selection: '{applicationAdvertisingSubsidySelection}'
			},
			listeners: {
				itemdblclick: 'onItemDblClick'
			}
		}
	]
});
