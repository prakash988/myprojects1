/**
 * External System Export Scheduler Dialog - ViewModel
 *
 * @author petr.darbujan
 * @since 23.02.2021
 */
Ext.define('PSAFS.view.admin.system.ExternalSystemExportSchedulerDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsExternalSystemExportSchedulerDialogModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'Ext.data.proxy.Memory'
	],

	stores: {
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'extsys/readAvailableMarketListForExport.json',
			model: 'BC.model.KeyValueModel',
			proxy: {
				extraParams: {
					exportType: '{schedulerData.exportType}',
				}
			},
			tContext: '{tContext}'
		},

		mandantStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
			// listeners: {
			// 	datachanged: 'onPromoCodeDataChange'
			// }
		},

		mandantSearchStore: {
			type: 'bcKeyValueStore',
			url: 'extsys/readAvailableMandantListForExport.json',
			model: 'BC.model.KeyValueModel',
			proxy: {
				extraParams: {
					marketId: '{schedulerData.market}',
					exportType: '{schedulerData.exportType}'
				}
			},
			tContext: '{tContext}'
		},
	},

	formulas: {
		marketBehavior: function (get) {
			const marketFieldPermissionLevel = get('schedulerData.marketFieldPermissionLevel'),
				exportType = get('schedulerData.exportType');

			return (marketFieldPermissionLevel === 'HIDDEN')
				? BC.utils.BehaviorUtils.behaviors.HIDDEN
				: (exportType)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
		},

		mandantBehavior: function (get) {
			const mandantFieldPermissionLevel = get('schedulerData.mandantFieldPermissionLevel'),
				exportType = get('schedulerData.exportType'),
				market = get('schedulerData.market'),
				exportFullCustomerHierarchy = get('schedulerData.exportFullCustomerHierarchy');

			return (mandantFieldPermissionLevel === 'ENABLED' && exportType && market && !exportFullCustomerHierarchy)
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.DISABLED;
		},
		exportFullCustomerHierarchyBehavior: function (get) {
			const exportType = BC.utils.RecordUtils.idOf(get('schedulerData.exportType'));
			return PSAFS.EnumMetadata.extsys.ExternalSystemExportType.constants.IFDB.name === exportType ? BC.utils.BehaviorUtils.behaviors.ENABLED : BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},
		includeHistoricCustomerRelationsBehavior: function (get) {
			return get('schedulerData.exportFullCustomerHierarchy') ? BC.utils.BehaviorUtils.behaviors.ENABLED : BC.utils.BehaviorUtils.behaviors.HIDDEN;
		}


	},

	data: {
		/** @type{PSAFS.extsys.ExternalSystemExportSchedulerOTO | null} data */
		schedulerData: null
	}
});