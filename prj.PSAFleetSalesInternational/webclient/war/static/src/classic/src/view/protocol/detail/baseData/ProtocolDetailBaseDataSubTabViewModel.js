/**
 * Protocol Detail Sub Tab ViewModel
 *
 * @author priyanka.khatawate
 * @since 24-09-2020
 */
Ext.define('PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolDetailBaseDataSubTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'Ext.data.reader.Json',
		'PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel',
		'PSAFS.modelGen.protocol.base.ProtocolStateOTOModel',
		'PSAFS.modelGen.system.AreaAssigmentOTOModel',
		'PSAFS.modelGen.system.MandantKeyValueOTOModel'
	],

	uses: [
		'BC.EnumMetadata'
	],

	stores: {
		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'protocol/readAvailableMandantList.json',
			model: 'PSAFS.modelGen.system.MandantKeyValueOTOModel',
			proxy: {
				extraParams: {
					customerId: '{protocolBaseData.customerId}',
				}
			},
			tContext: '{tContext}'
		},

		protocolOwnerStore: {
			type: 'bcKeyValueStore',
			url: 'protocol/readAvailableProtocolOwnerAreaList.json',
			model: 'PSAFS.modelGen.system.AreaAssigmentOTOModel',
			proxy: {
				extraParams: {
					customerId: '{protocolBaseData.customerId}',
					mandantId: '{protocolBaseData.mandant.id}',
					protocolId: '{protocolBaseData.protocolId}',
				}
			},
			tContext: '{tContext}'
		},

		protocolTypeStore: {
			type: 'bcKeyValueStore',
			url: 'protocol/readAvailableProtocolTypeList.json',
			model: 'BC.model.KeyValueModel',
			proxy: {
				extraParams: {
					customerId: '{protocolBaseData.customerId}',
					mandantId: '{protocolBaseData.mandant.id}',
					protocolId: '{protocolBaseData.protocolId}',
					validSince: '{protocolBaseData.validSince}',
				}
			},
			tContext: '{tContext}'
		},

		promoCodeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			},
			listeners: {
				datachanged: 'onPromoCodeDataChange'
			}
		},

		searchPromoCodeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},

		protocolFinancingTypeStore: {
			type: 'bcStore',
			url: 'protocol/readAvailableProtocolFinancingTypeList.json',
			model: 'BC.model.KeyValueModel',
			proxy: {
				extraParams: {
					customerId: '{protocolBaseData.customerId}',
					mandantId: '{protocolBaseData.mandant.id}',
					protocolId: '{protocolBaseData.protocolId}',
					validSince: '{protocolBaseData.validSince}',
				}
			},
			addEmptyValue: true,
			tContext: '{tContext}'
		},

		cashCcbCodeStore: {
			type: 'bcStore',
			url: 'protocol/readAvailableCashCcbCodeList.json',
			model: 'BC.model.KeyValueModel',
			proxy: {
				extraParams: {
					customerId: '{protocolBaseData.customerId}',
					protocolId: '{protocolBaseData.protocolId}',
					protocolTypeId: '{protocolBaseData.protocolType.id}',
					protocolValidSince: '{protocolBaseData.validSince}'
				}
			},
			addEmptyValue: true,
			tContext: '{tContext}'
		},

		leaserCcbCodeStore: {
			type: 'bcStore',
			url: 'protocol/readAvailableLeaserCcbCodeList.json',
			model: 'BC.model.KeyValueModel',
			proxy: {
				extraParams: {
					customerId: '{protocolBaseData.customerId}',
					protocolId: '{protocolBaseData.protocolId}',
					protocolTypeId: '{protocolBaseData.protocolType.id}',
					protocolValidSince: '{protocolBaseData.validSince}'
				}
			},
			addEmptyValue: true,
			tContext: '{tContext}'
		},

		tcoCodeStore: {
			type: 'bcStore',
			url: 'protocol/readAvailableTcoCodeList.json',
			model: 'BC.model.KeyValueModel',
			proxy: {
				extraParams: {
					protocolId: '{protocolBaseData.protocolId}',
					protocolTypeId: '{protocolBaseData.protocolType.id}',
					protocolValidSince: '{protocolBaseData.validSince}'
				}
			},
			addEmptyValue: true,
			tContext: '{tContext}'
		},

		protocolStateStore: {
			type: 'bcKeyValueStore',
			url: 'protocol/readAvailableProtocolStateList.json',
			model: 'PSAFS.modelGen.protocol.base.ProtocolStateOTOModel',
			proxy: {
				extraParams: {
					customerId: '{protocolBaseData.customerId}',
					mandantId: '{protocolBaseData.mandant.id}',
					protocolId: '{protocolBaseData.protocolId}',
					validSince: '{protocolBaseData.validSince}',
					validUntil: '{protocolBaseData.validUntil}',
					promoCodeList: '{protocolBaseData.promoCodeList}',
				},
				reader: {
					listeners: {
						responsedata: function (reader, result) {
							/** @type {PSAFS.protocol.base.ProtocolStateOTO[] / BC.KeyValueOTO[]} */
							const data = result.data;

							if (result.success && data) {
								for (let i = 0; i < data.length; i++) {
									if (data[i].protocolState) {
										data[i].id = data[i].protocolState.id;
										data[i].text = data[i].protocolState.text;
									}
								}
							}
						}
					}
				}
			},
			listeners: {
				beforeload: 'onProtocolStateStoreBeforeLoad'
			},
			tContext: '{tContext}'
		},

		responsibleUserGroupStore: {
			type: 'bcStore',
			model: BC.model.KeyValueOTOModel,
			proxy: {
				type: 'memory',
			}
		}
	},

	formulas: {
		validFromBehavior: function (get) {
			const mandant = get('protocolBaseData.mandant'),
				subTabMode = get('subTabMode');

			/** @type{PSAFS.protocol.base.ProtocolBaseDataOTO} */
			const protocolBaseData = get('protocolBaseData');


			return (protocolBaseData.validSinceFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				? (subTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(mandant))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[protocolBaseData.mandantFieldPermissionLevel];
		},
		validUntilBehavior: function (get) {
			const validSince = get('protocolBaseData.validSince'),
				subTabMode = get('subTabMode');

			/** @type{PSAFS.protocol.base.ProtocolBaseDataOTO} */
			const protocolBaseData = get('protocolBaseData');


			return (protocolBaseData.validUntilFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				? (subTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(validSince) || !Ext.isDate(validSince))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[protocolBaseData.validUntilFieldPermissionLevel];
		},

		protocolOwnerAreaBehavior: function (get) {
			const mandant = get('protocolBaseData.mandant'),
				protocolType = get('protocolBaseData.protocolType'),
				protocolOwnerAreaFieldPermissionLevel = get('protocolBaseData.protocolOwnerAreaFieldPermissionLevel'),
				subTabMode = get('subTabMode');

			return (BC.utils.BehaviorUtils.isEnabled(protocolOwnerAreaFieldPermissionLevel))
				? (subTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(mandant) || Ext.isEmpty(protocolType))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[protocolOwnerAreaFieldPermissionLevel];
		},

		protocolTypeBehavior: function (get) {
			const validUntil = get('protocolBaseData.validUntil'),
				subTabMode = get('subTabMode');

			/** @type{PSAFS.protocol.base.ProtocolBaseDataOTO} */
			const protocolBaseData = get('protocolBaseData');


			return (protocolBaseData.protocolTypeFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				? (subTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(validUntil) || !Ext.isDate(validUntil))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[protocolBaseData.protocolTypeFieldPermissionLevel];
		},

		responsibleUserGroupBehavior: function (get) {
			const protocolState = get('protocolBaseData.protocolState'),
				subTabMode = get('subTabMode');

			/** @type{PSAFS.protocol.base.ProtocolBaseDataOTO} */
			const protocolBaseData = get('protocolBaseData');


			return (protocolBaseData.responsibleUserGroupPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				? (subTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(protocolState))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[protocolBaseData.responsibleUserGroupPermissionLevel];
		},

		validSinceFieldStyle: function (get) {
			/** @type{PSAFS.protocol.base.ProtocolBaseDataOTO} */
			const protocolBaseData = get('protocolBaseData');
			const minimalValidSince = get('minimalValidSince'),
				validSince = get('protocolBaseData.validSince');

			return (protocolBaseData && BC.utils.BehaviorUtils.isEnabled(protocolBaseData.validUntilFieldPermissionLevel) && (validSince < minimalValidSince))
				? 'background-color: #ffcccc;'
				: 'background-color: transparent;';
		},

		protocolStateBehavior: {
			bind: {
				promoCodeContainsData: '{promoCodeContainsData}',
				protocolStatePermissionLevel: '{protocolBaseData.protocolStatePermissionLevel}',
				subTabMode: '{subTabMode}'
			},
			get: function (val) {
				if (val.protocolStatePermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (val.protocolStatePermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					if (val.promoCodeContainsData === true && val.subTabMode !== BC.utils.BehaviorUtils.modes.view) {
						return BC.utils.BehaviorUtils.behaviors.ENABLED;
					} else {
						return BC.utils.BehaviorUtils.behaviors.DISABLED;
					}
				}
			}
		},

		effectiveMaximalValidSince: {
			bind: {
				validUntil: '{protocolBaseData.validUntil}',
				maximalValidSince: '{maximalValidSince}'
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

		protocolBenefitFieldsetHidden: {
			bind: '{protocolBaseData}',
			get: function (protocolBaseData) {
				if (!Ext.isEmpty(protocolBaseData) && protocolBaseData.hasOwnProperty('protocolBenefitListPermissionLevel')) {
					return protocolBaseData.protocolBenefitListPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else {
					return true;
				}
			}
		},

		protocolBenefitDetailBtnBehavior: {
			bind: {
				subTabMode: '{subTabMode}',
				selectedBenefitRecord: '{selectedBenefitRecord}'
			},
			get: function (data) {
				return (data.subTabMode && data.subTabMode !== BC.utils.BehaviorUtils.modes.view)
					? Ext.isEmpty(data.selectedBenefitRecord)
						? BC.utils.BehaviorUtils.behaviors.DISABLED
						: BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		protocolBenefitRemoveBtnBehavior: {
			bind: {
				subTabMode: '{subTabMode}',
				selectedBenefitRecord: '{selectedBenefitRecord}'
			},
			get: function (data) {
				return (data.subTabMode && data.subTabMode !== BC.utils.BehaviorUtils.modes.view)
					? Ext.isEmpty(data.selectedBenefitRecord)
						? BC.utils.BehaviorUtils.behaviors.DISABLED
						: BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		availableProtocolBenefitListExtraParams: {
			bind: {
				customerId: '{protocolBaseData.customerId}',
				protocolId: '{protocolBaseData.protocolId}'

			},
			get: function (data) {
				return {
					customerId: data.customerId,
					protocolId: data.protocolId
				}
			}
		},
	},

	data: {
		subTabMode: BC.utils.BehaviorUtils.modes.view,
		/* protocolId: is located in parent VM - ProtocolDetailViewModel */

		//---------------------------------------------------------------------------


		/** @type{PSAFS.protocol.base.ProtocolBaseDataOTO | null} */
		protocolBaseData: null,
		protocolRequestCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		protocolCancellationRequestCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		promoCodeContainsData: false,
		minimalValidSince: null,
		maximalValidSince: null,
		storeItems: null,
		skippedProtocolBusinessRuleValidationList: []
	}
});