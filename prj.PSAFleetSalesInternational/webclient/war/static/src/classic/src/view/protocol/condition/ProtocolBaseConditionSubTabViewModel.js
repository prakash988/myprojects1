/**
 * Protocol Base Condition Detail Tab ViewModel
 *
 * @author Vivek.gn
 * @since 14-10-2020
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBaseConditionSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolBaseConditionSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionLeaserItemOTOModel',
		'PSAFS.modelGen.system.UserKeyValueOTOModel'
	],

	stores: {
		baseConditionMarketStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel',
			url: 'protocolType/readAvailableMarketList.json'
		},

		baseConditionMandantStore: {
			type: 'bcKeyValueStore',
			url: 'protocolType/readAvailableMandantList.json',
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{protocolBaseConditionBaseData.market.id}'
				}
			}
		},

		baseConditionProtocolType: {
			type: 'bcStore',
			tContext: '{tContext}',
			model: 'BC.modelGen.KeyValueOTOModel',
			url: 'protocolBaseCondition/readAvailableProtocolTypeList.json',
			proxy: {
				extraParams: {
					marketId: '{protocolBaseConditionBaseData.market.id}',
					mandantId: '{protocolBaseConditionBaseData.mandant.id}',
					protocolBaseConditionId: '{protocolBaseConditionBaseData.protocolBaseConditionId}',
					searchPattern: null
				}
			},
			listeners: {
				datachanged: 'onProtocolTypeStoreLoad'
			}
		},

		baseConditionCarModelSetType: {
			type: 'bcStore',
			tContext: '{tContext}',
			model: 'BC.modelGen.KeyValueOTOModel',
			url: 'protocolBaseCondition/readAvailableCarModelSetList.json',
			proxy: {
				extraParams: {
					protocolBaseConditionId: '{protocolBaseConditionId}',
					protocolTypeId: '{protocolTypeSelection.id}',
					validSince: '{protocolBaseConditionBaseData.validSince}',
					validUntil: '{protocolBaseConditionBaseData.validUntil}'
				}
			},
			listeners: {
				beforeload: 'onCarModelSetBeforeLoad',
				datachanged: 'onCarModelStoreLoad'
			}
		},

		promoCodeSearchStore: {
			type: 'bcStore',
			tContext: '{tContext}',
			model: 'BC.modelGen.KeyValueOTOModel',
			url: 'protocolBaseCondition/readAvailablePromoCodeList.json',
			proxy: {
				extraParams: {
					marketId: '{protocolBaseConditionBaseData.market.id}',
					mandantId: '{protocolBaseConditionBaseData.mandant.id}',
					protocolBaseConditionId: '{protocolBaseConditionBaseData.protocolBaseConditionId}',
					validSince: '{protocolBaseConditionBaseData.validSince}',
					validUntil: '{protocolBaseConditionBaseData.validUntil}'
				}
			}
		},

		acceptedPromoCodeStore: {
			type: 'bcGridStore',
			model: 'BC.modelGen.KeyValueOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		promoCodeMultiselectorStore: {
			type: 'bcGridStore',
			model: 'BC.modelGen.KeyValueOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		defaultPromoCodeStore: {
			type: 'bcGridStore',
			model: 'BC.modelGen.KeyValueOTOModel',
			proxy: {
				type: 'memory'
			}
		},
		tcoCodeStore: {
			type: 'bcKeyValueStore',
			proxy: 'memory',
		},
		cashCcbCodeStore: {
			type: 'bcKeyValueStore',
			proxy: 'memory',
		},
		leaserCcbCodeStore: {
			type: 'bcKeyValueStore',
			proxy: 'memory',
		},

		leaserListStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionLeaserItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		searchLeaserListStore: {
			type: 'bcStore',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionLeaserItemOTOModel',
			url: 'protocolBaseCondition/readAvailableProtocolBaseConditionLeaserList.json',
			proxy: {
				extraParams: {
					marketId: '{protocolBaseConditionBaseData.market.id}',
					excludedCustomerIdList: '{excludedCustomerIdList}'
				}
			}
		}
	},

	formulas: {

		protocolCreationStrategyDisabled: {
			bind: {
				carModelSetTypeId: '{protocolBehaviorInfo.carModelSetType.id}',
				mode: '{baseConditionTabMode}'
			},
			get: function (data) {
				return !(data.mode !== BC.utils.BehaviorUtils.modes.view && (data.carModelSetTypeId === PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.STANDARD.name));
			}
		},
		carModelSupportedDisabled: {
			bind: {
				carModelSetTypeId: '{protocolBehaviorInfo.carModelSetType.id}',
				mode: '{baseConditionTabMode}'
			},
			get: function (data) {
				return !(data.mode !== BC.utils.BehaviorUtils.modes.view && (data.carModelSetTypeId === PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.CUSTOM.name));
			}
		},

		baseConditionModificationBtnMb: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBaseDataOTOModel.metadata.protocolBaseConditionBaseDataModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		mandantBehavior: {
			bind: {
				market: '{protocolBaseConditionBaseData.market}',
				mandantFieldPermissionLevel: '{mandantFieldPermissionLevel}',
				baseConditionTabMode: '{baseConditionTabMode}'
			},
			get: function (val) {
				const mandantFieldPermission = val.mandantFieldPermissionLevel,
					baseConditionTabMode = val.baseConditionTabMode;

				let mandantBehavior;


				if (mandantFieldPermission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					mandantBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (mandantFieldPermission === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
					mandantBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					if (!Ext.isEmpty(val.market)) {
						if (baseConditionTabMode === BC.utils.BehaviorUtils.modes.view) {
							mandantBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
						} else {
							mandantBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
						}
					} else {
						mandantBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
					}
				}
				return mandantBehavior;
			}
		},

		protocolTypeBehavior: function (get) {
			const market = get('protocolBaseConditionBaseData.market'),
				mandant = get('protocolBaseConditionBaseData.mandant'),

				subTabMode = get('baseConditionTabMode');

			/** @type{PSAFS.protocol.condition.ProtocolBaseConditionBaseDataOTO} */
			const protocolBaseConditionBaseData = get('protocolBaseConditionBaseData');


			return (protocolBaseConditionBaseData.protocolTypeFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				? (subTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(market) || Ext.isEmpty(mandant))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[protocolBaseConditionBaseData.protocolTypeFieldPermissionLevel];
		},

		carModelSetBehavior: function (get) {
			const
				validSince = get('protocolBaseConditionBaseData.validSince'),
				validUntil = get('protocolBaseConditionBaseData.validUntil'),
				protocolType = get('protocolBaseConditionBaseData.protocolType'),
				carModelSetFieldPermissionLevel = get('protocolBaseConditionBaseData.carModelSetFieldPermissionLevel'),
				baseConditionTabMode = get('baseConditionTabMode');


			return (carModelSetFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				? (baseConditionTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(protocolType) || !Ext.isDate(validSince) || !Ext.isDate(validUntil))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[carModelSetFieldPermissionLevel];
		},

		promoCodeBtnBehavior: {
			bind: {
				market: '{protocolBaseConditionBaseData.market}',
				mandant: '{protocolBaseConditionBaseData.mandant}',
				validSince: '{protocolBaseConditionBaseData.validSince}',
				validUntil: '{protocolBaseConditionBaseData.validUntil}',
				promoCodesFieldPermissionLevel: '{promoCodesFieldPermissionLevel}',
				baseConditionTabMode: '{baseConditionTabMode}'

			},
			get: function (val) {
				const promoCodesFieldPermission = val.promoCodesFieldPermissionLevel,
					baseConditionTabMode = val.baseConditionTabMode;

				let promoCodeBehavior;


				if (promoCodesFieldPermission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					promoCodeBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (promoCodesFieldPermission === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
					promoCodeBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					if (!Ext.isEmpty(val.market) && !Ext.isEmpty(val.mandant) && !Ext.isEmpty(val.validSince) && !Ext.isEmpty(val.validUntil)) {
						if (baseConditionTabMode === BC.utils.BehaviorUtils.modes.view) {
							promoCodeBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
						} else {
							promoCodeBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
						}
					} else {
						promoCodeBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
					}
				}
				return promoCodeBehavior;
			}
		},

		promoCodeHidden: {
			bind: {
				promoCodesFieldPermissionLevel: '{promoCodesFieldPermissionLevel}',
				baseConditionTabMode: '{baseConditionTabMode}'
			},
			get: function (val) {
				if (val.baseConditionTabMode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				} else if (val.promoCodesFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return true;
				} else {
					return false;
				}
			}
		},

		promoCodeFieldSetHidden: {
			bind: {
				promoCodesFieldPermissionLevel: '{promoCodesFieldPermissionLevel}'
			},
			get: function (val) {
				if (val.promoCodesFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return true;
				} else {
					return false;
				}
			}
		},

		maximalValidSince: {
			bind: {
				validUntil: '{protocolBaseConditionBaseData.validUntil}',
				maximalValidSince: '{protocolBaseConditionBaseData.maximalValidSince}'
			},
			get: function (data) {
				if (!data.validUntil) {
					return data.maximalValidSince;
				}
				if (!data.maximalValidSince) {
					return data.validUntil;
				}

				return data.validUntil < data.maximalValidSince ? data.validUntil : data.maximalValidSince;
			}
		},

		minimalValidUntil: {
			bind: {
				validSince: '{protocolBaseConditionBaseData.validSince}',
				minimalValidUntil: '{protocolBaseConditionBaseData.minimalValidUntil}'
			},
			get: function (data) {
				if (!data.validSince) {
					return data.minimalValidUntil;
				}
				if (!data.minimalValidUntil) {
					return data.validSince;
				}

				return data.validSince > data.minimalValidUntil ? data.validSince : data.minimalValidUntil;
			}
		},

		leaserFieldHidden: {
			bind: {
				permissionLevel: '{protocolBaseConditionBaseData.protocolBaseConditionLeaserListFieldPermissionLevel}'
			},
			get: function (data) {
				return (data.permissionLevel === 'HIDDEN');
			}
		},

		leaserCCBBehavior: {
			bind: {
				mode: '{baseConditionTabMode}',
				ccbUsageType: '{protocolBaseConditionBaseData.ccbUsageType}'
			},
			get: function (data) {
				if (data.ccbUsageType === PSAFS.EnumMetadata.protocol.ProtocolBaseConditionCcbUsageType.constants.SEPARATED.name || data.ccbUsageType.id === PSAFS.EnumMetadata.protocol.ProtocolBaseConditionCcbUsageType.constants.SEPARATED.name) {
					if(data.mode === BC.utils.BehaviorUtils.modes.view){
						return BC.utils.BehaviorUtils.behaviors.READ_ONLY;
					}
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		removeLeaserBehavior: {
			bind: {
				mode: '{baseConditionTabMode}',
				selectedLeaser: '{selectedLeaser}',
				permissionLevel: '{protocolBaseConditionBaseData.protocolBaseConditionLeaserListFieldPermissionLevel}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.selectedLeaser && BC.utils.BehaviorUtils.isEnabled(data.permissionLevel)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		}
	},

	/**
	 * @returns {boolean}
	 */
	isCreateMode: function () {
		return (this.get('baseConditionTabMode') === BC.utils.BehaviorUtils.modes.create);
	},

	data: {
		protocolBaseConditionBaseData: null,
		marketId: null,
		mandantId: null,
		protocolBehaviorInfo: null,
		protocolLevel: null,
		salesType: null,
		protocolBaseConditionBaseDataModificationPermissionLevel: null,
		protocolTypeSelection: null,
		protocolBuybackType: null,
		promoCodesFieldPermissionLevel: null,
		marketFieldPermissionLevel: null,
		mandantFieldPermissionLevel: null,
		protocolTypeFieldPermissionLevel: null,

		excludedCustomerIdList: null,
		selectedLeaser: null
	}
});