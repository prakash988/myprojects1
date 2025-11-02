/**
 *
 * @author adam.dressler
 * @since 04.04.2019
 */
Ext.define('PSAFS.view.customer.advertisingSubsidy.ApplicationAdvertisingSubsidySubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsApplicationAdvertisingSubsidySubTab',

	requires: [
		'PSAFS.i18n',
		'PSAFS.view.customer.advertisingSubsidy.ApplicationAdvertisingSubsidySubTabController',
		'PSAFS.view.customer.advertisingSubsidy.ApplicationAdvertisingSubsidySubTabViewModel',
		'PSAFS.view.customer.advertisingSubsidy.utils.ApplicationAdvertisingSubsidyGrid'
	],

	viewModel: { type: 'psafsApplicationAdvertisingSubsidySubTabViewModel' },
	controller: /* */ 'psafsApplicationAdvertisingSubsidySubTabController',

	title: PSAFS.i18n.text.car.title.APPLICATIONADVERTISINGSUBSIDY,

	listeners: {
		activate: 'onActivateRefresh'
	},

    items: [
		{
			xtype: 'psafsApplicationAdvertisingSubsidyGrid',
			gridConfig: 'later',
			bind: {
				selection: '{applicationAdvertisingSubsidySelection}',
				store: '{applicationAdvertisingSubsidyStore}',
				gridConfig: '{gridConfig}'
			}
		}
    ]
});
