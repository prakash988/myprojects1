/**
 * Retail-Forecasting - Limits/Ziele tab view model
 *
 * @author jakub.moravec
 * @since 19.10.20200
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingLimitsZieleTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmRetailForecastingLimitsZieleTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'HDSM.modelGen.retailforecast.ForecastItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		limitsZieleStore: {
			type: 'tree',
			root: {
				visible: false
			},
			proxy: {
				type: 'memory'
			},
			model: 'HDSM.modelGen.retailforecast.ForecastItemOTOModel'
		},

		yearStore: {
			type: 'bcPrimitiveValueStore',
			url: 'retailforecasting/readLimitZielDataYear4Combo.json',
			tContext: '{tContext}'
		},
	},

	formulas: {
		limitModifyBehavior: {
			bind: {
				limitModifyPermission: '{limitModifyPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return { hidden: true, disabled: false };
				}
				if (data.limitModifyPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return { hidden: true, disabled: false };
				}
				if (data.limitModifyPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return { hidden: false, disabled: false };
				}
				return { hidden: true, disabled: false };
			}
		},

		forecastRefreshBehavior: {
			bind: {
				filterAnwendenDisabled: '{filterAnwendenDisabled}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.masterTabMode === BC.utils.BehaviorUtils.modes.edit) {
					return { hidden: true, disabled: false };
				}
				if (data.filterAnwendenDisabled) {
					return { hidden: false, disabled: true };
				}
				return { hidden: false, disabled: false };
			}
		},

		filterAnwendenBtnDisabled: {
			bind: {
				filterAnwendenDisabled: '{filterAnwendenDisabled}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.masterTabMode === BC.utils.BehaviorUtils.modes.edit) {
					return true;
				}
				if (data.filterAnwendenDisabled) {
					return true;
				}
				return false;
			}
		}
	},

	data: {
		masterTabMode: BC.utils.BehaviorUtils.modes.view,
		modellSetList: undefined,
		filterData: undefined,
		filterAnwendenDisabled: true,
		filterDataChanged: true,
		limitModifyPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
	}
});