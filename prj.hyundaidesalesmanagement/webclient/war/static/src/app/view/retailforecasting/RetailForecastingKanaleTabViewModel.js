/**
 * Retail-Forecasting - Kanale tab view model
 *
 * @author jakub.moravec
 * @since 19.10.20200
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingKanaleTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmRetailForecastingKanaleTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel',
		'HDSM.modelGen.retailforecast.VertriebKanalItemITOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		kanaleStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.retailforecast.VertriebKanalItemITOModel',
			proxy: {
				type: 'memory'
			},
		},

		jahrComboStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'retailforecasting/readVertriebKanalFilterDataYear4Combo.json'
		},

		monatKopierenComboStore: {
			type: 'bcLocalizedEnumStore',
			tContext: '{tContext}',
			url: 'retailforecasting/readVertriebKanalCopyMonthList4Combo.json',
			listeners: {
				beforeload: 'onMonatKopierenBeforeLoad'
			}
		},

		modellSearchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'retailforecasting/readModelSetListForRetailForecasting4Combo.json',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			listeners: {
				beforeload: 'onModellSearchBeforeLoad'
			}
		},

		typStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			},
			fields: ['id', 'text'],
			data: [
				['STANDARD', 'Standard'],
				['OPTIONAL', 'Optional']
			]
		}
	},

	formulas: {
		btnHidden: {
			bind: '{masterTabMode}',
			get: function (masterTabMode) {
				return masterTabMode === BC.utils.BehaviorUtils.modes.view;
			}
		},
		kanalName: {
			bind: '{selectedKanaleRecord}',
			get: function (selectedKanaleRecord) {
				if (selectedKanaleRecord) {
					return 'Möchten Sie wirklich den Kanal "' + selectedKanaleRecord.data.name + '" löschen?';
				}
				return '';
			}
		},

		jahrComboDisabled: {
			bind: '{masterTabMode}',
			get: function (masterTabMode) {
				return masterTabMode === BC.utils.BehaviorUtils.modes.edit;
			}
		},

		monatComboDisabled: {
			bind: {
				masterTabMode: '{masterTabMode}',
				filterData: '{filterData}'
			},
			get: function (data) {
				return data.masterTabMode === BC.utils.BehaviorUtils.modes.edit || (data.filterData && data.filterData.year === null);
			}
		},

		filterButtonDisabled: {
			bind: {
				masterTabMode: '{masterTabMode}',
				filterData: '{filterData}'
			},
			get: function (data) {
				return data.masterTabMode === BC.utils.BehaviorUtils.modes.edit || (data.filterData && data.filterData.year === null);
			}
		},

		vertriebKanalCopierenBehavior: {
			bind: {
				vertriebKanalCopierenPermission: '{vertriebKanalCopierenPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return { hidden: true, disabled: false };
				}
				if (data.vertriebKanalCopierenPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return { hidden: true, disabled: false };
				}
				if (data.vertriebKanalCopierenPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return { hidden: false, disabled: false };
				}
				return { hidden: true, disabled: false };
			}
		},

		vertriebKanalBearbeitenBehavior: {
			bind: {
				vertriebKanalBearbeitenPermission: '{vertriebKanalBearbeitenPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return { hidden: true, disabled: false };
				}
				if (data.vertriebKanalBearbeitenPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return { hidden: true, disabled: false };
				}
				if (data.vertriebKanalBearbeitenPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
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
				return !!data.filterAnwendenDisabled;
			}
		},

		btnUpBehavior: {
			bind: {
				selectedRecord: '{selectedKanaleRecord}',
				btnHidden: '{btnHidden}',
				kanaleStore: '{kanaleStore}'
			},
			get: function (data) {
				if (data.btnHidden) {
					return { hidden: true, disabled: false };
				} else if (!data.selectedRecord) {
					return { hidden: false, disabled: true };
				} else if (data.kanaleStore.data.items[0].id === data.selectedRecord.id) {
					return { hidden: false, disabled: true };
				} else {
					return { hidden: false, disabled: false };
				}
			}
		},

		btnDownBehavior: {
			bind: {
				selectedRecord: '{selectedKanaleRecord}',
				btnHidden: '{btnHidden}',
				kanaleStore: '{kanaleStore}'
			},
			get: function (data) {
				if (data.btnHidden) {
					return { hidden: true, disabled: false };
				} else if (!data.selectedRecord) {
					return { hidden: false, disabled: true };
				} else if (data.kanaleStore.data.items[data.kanaleStore.data.length - 1].id === data.selectedRecord.id) {
					return { hidden: false, disabled: true };
				} else {
					return { hidden: false, disabled: false };
				}
			}
		}
	},

	data: {
		masterTabMode: BC.utils.BehaviorUtils.modes.view,
		filterData: undefined,
		monatDialogValue: null,
		selectedKanaleRecord: null,
		copyOptional: true,
		copyStandard: true,
		override: true,
		filterDataChanged: true,
		filterAnwendenDisabled: true,
		vertriebKanalCopierenPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
	}
});