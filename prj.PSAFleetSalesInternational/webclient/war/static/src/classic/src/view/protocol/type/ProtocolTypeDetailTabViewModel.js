/**
 * View Model for ProtocolTypeDetailTab
 *
 * @author bretislav.kindl
 * @since 18.09.2020
 */
Ext.define('PSAFS.view.protocol.type.ProtocolTypeDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolTypeDetailTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.type.NewProtocolTypeITOModel'
	],

	stores: {
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'protocolType/readMarketList.json',
			tContext: '{tContext}',
		},
		brandStore: {
			type: 'bcKeyValueStore',
			url: 'protocolType/readMandantList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{selectedMarket.id}'
				}
			}
		},
		protocolSalesTypeStore: {
			type: 'bcKeyValueStore',
			url: 'protocolType/readAvailableProtocolSalesTypeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					protocolLevel: '{selectedProtocolLevel.id}'
				}
			}
		},
	},

	formulas: {
		protocolCreationStrategyDisabled: {
			bind: {
				carModelSetTypeId: '{protocolDataRecord.carModelSetType.id}',
				fieldsPermissionDisabled: '{fieldsPermissionDisabled}',
				mode: '{subTabMode}'
			},
			get: function (data) {
				return !(data.mode !== BC.utils.BehaviorUtils.modes.view && !data.fieldsPermissionDisabled && (data.carModelSetTypeId === PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.STANDARD.name));
			}
		},
		carModelSupportedDisabled: {
			bind: {
				carModelSetTypeId: '{protocolDataRecord.carModelSetType.id}',
				fieldsPermissionDisabled: '{fieldsPermissionDisabled}',
				mode: '{subTabMode}'
			},
			get: function (data) {
				return !(data.mode !== BC.utils.BehaviorUtils.modes.view && !data.fieldsPermissionDisabled && (data.carModelSetTypeId === PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.CUSTOM.name));
			}
		},
		fieldsPermissionDisabled: {
			bind: {
				protocolDataRecord: '{protocolDataRecord}',
				mode: '{subTabMode}'
			}
			,
			get: function (data) {
				return !(data.mode !== BC.utils.BehaviorUtils.modes.view && (data.protocolDataRecord.protocolBehaviorFieldsPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.DISABLED.name));
			}
		}
	},

	data: {
		/**
		 * @type {PSAFS.modelGen.protocol.type.NewProtocolTypeITOModel} protocolDataRecord
		 */
		protocolDataRecord: Ext.create('PSAFS.modelGen.protocol.type.NewProtocolTypeITOModel'),
		subTabMode: BC.utils.BehaviorUtils.modes.view,
		selectedMarket: null,
		selectedBrand: null,
		selectedProtocolLevel: null,
		selectedSalesType: null,
		salesTypeDisabled: false,
		mandantDisabled: false
	}
})