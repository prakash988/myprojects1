/**
 * Scoring Group SubTab View Model
 *
 * @author ilja.meleskevic
 * @since 21/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.ScoringGroupBaseDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsScoringGroupBaseDataSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeItemOTOModel',
	],

	stores: {
		scoringGroupBaseDataMarketStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
			url: 'scoringGroup/readAvailableMarketList.json',
		},

		scoringGroupBaseDataMandantStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
			url: 'scoringGroup/readAvailableMandantList.json',
			proxy: {
				extraParams: {
					marketId: '{scoringGroupBaseData.market.id}'
				},
			},
		},

		scoringGroupModelSetStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
			url: 'scoringGroup/readAvailableCarModelSetList.json',
			proxy: {
				extraParams: {
					marketId: '{scoringGroupBaseData.market.id}',
					mandantId: '{scoringGroupBaseData.mandant.id}',
					scoringGroupId: '{scoringGroupBaseData.scoringGroupId}'
				},
			},
		},

		scoringGroupBaseDataProtocolValidityStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
			url: 'scoringGroup/readAvailableProtocolValidityList.json'
		},

		protocolTypeListStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeItemOTOModel',
			proxy: {
				type: 'memory'
			},
		},
	},
	formulas: {

		mandantBehavior: {
			bind: {
				market: '{scoringGroupBaseData.market}',
				mandantFieldPermissionLevel: '{mandantFieldPermissionLevel}',
				scoringGroupTabMode: '{scoringGroupTabMode}'
			},
			get: function (data) {
				const mandantFieldPermission = data.mandantFieldPermissionLevel,
					scoringGroupTabMode = data.scoringGroupTabMode;

				let mandantBehavior;


				if (mandantFieldPermission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					mandantBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (mandantFieldPermission === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
					mandantBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					if (!Ext.isEmpty(data.market)) {
						if (scoringGroupTabMode === BC.utils.BehaviorUtils.modes.view) {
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

		modelSetBehavior: function (get) {
			const mandant = get('scoringGroupBaseData.mandant'),
				carModelSetFieldPermissionLevel = get('scoringGroupBaseData.carModelSetFieldPermissionLevel'),
				scoringGroupTabMode = get('scoringGroupTabMode');

			return (carModelSetFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
				? (scoringGroupTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(mandant))
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors[carModelSetFieldPermissionLevel];
		},

		addProtocolTypeBehavior: {
			bind: {
				mode: '{scoringGroupTabMode}',
				market: '{scoringGroupBaseData.market}',
				mandant: '{scoringGroupBaseData.mandant}',
				maximalProtocolTypeCount: '{scoringGroupBaseData.maximalProtocolTypeCount}',
				protocolTypeList: '{scoringGroupBaseData.protocolTypeList}',
				permissionLevel: '{scoringGroupBaseData.protocolTypeListFieldPermissionLevel}'
			},
			get: function (data) {

				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (!Ext.isEmpty(data.market) && !Ext.isEmpty(data.mandant) && BC.utils.BehaviorUtils.isEnabled(data.permissionLevel)) {
					if (data.maximalProtocolTypeCount === null) {
						return BC.utils.BehaviorUtils.behaviors.ENABLED;
					}
					if (data.protocolTypeList.length < data.maximalProtocolTypeCount) {
						return BC.utils.BehaviorUtils.behaviors.ENABLED;
					}
				}

				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		saveScoringGroupBehavior: {
			bind: {
				mode: '{scoringGroupTabMode}',
				market: '{scoringGroupBaseData.market}',
				mandant: '{scoringGroupBaseData.mandant}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (!Ext.isEmpty(data.market) && !Ext.isEmpty(data.mandant)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		removeProtocolTypeBehavior: {
			bind: {
				mode: '{scoringGroupTabMode}',
				selectedProtocolType: '{selectedRecord}',
				permissionLevel: '{scoringGroupBaseData.protocolTypeListFieldPermissionLevel}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.selectedProtocolType && BC.utils.BehaviorUtils.isEnabled(data.permissionLevel)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		// maximalValidSince: {
		// 	bind: {
		// 		validUntil: '{scoringGroupBaseData.validUntil}',
		// 		maximalValidSince: '{scoringGroupBaseData.maximalValidSince}'
		// 	},
		// 	get: function (data) {
		// 		if (!data.validUntil) {
		// 			return data.maximalValidSince;
		// 		}
		// 		if (!data.maximalValidSince) {
		// 			return data.validUntil;
		// 		}
		// 		return data.validUntil < data.maximalValidSince ? data.validUntil : data.maximalValidSince;
		// 	}
		// },
		//
		// minimalValidSince: {
		// 	bind: {
		// 		validSince: '{scoringGroupBaseData.validSince}'
		// 	},
		// 	get: function (data) {
		// 		if (!data.validSince) {
		// 			return data.minimalValidUntil;
		// 		}
		// 		if (!data.minimalValidUntil) {
		// 			return data.validSince;
		// 		}
		// 		return data.validSince;
		//
		// 	}
		// },

		automaticScoringCheckboxBehavior: {
			bind: {
				permissionLevel: '{scoringGroupBaseData.isAutomaticScoringAllowedFieldPermissionLevel}',
				scoringGroupTabMode: '{scoringGroupTabMode}',
			},
			get: function (data) {

				const scoringGroupTabMode = data.scoringGroupTabMode;

				let automaticScoringAllowedBehavior;
				if (scoringGroupTabMode === BC.utils.BehaviorUtils.modes.view) {
					automaticScoringAllowedBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else if (data.permissionLevel) {
					automaticScoringAllowedBehavior = BC.utils.BehaviorUtils.behaviors[data.permissionLevel]
				} else {
					automaticScoringAllowedBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
				}

				return automaticScoringAllowedBehavior;
			}
		},

		automaticProtocolApprovalCheckboxBehavior: {
			bind: {
				automaticScoringAllowed: '{scoringGroupBaseData.automaticScoringAllowed}',
				scoringGroupTabMode: '{scoringGroupTabMode}',
			},
			get: function (data) {
				const scoringGroupTabMode = data.scoringGroupTabMode;

				let automaticProtocolApprovalCheckboxBehavior;
				if (scoringGroupTabMode === BC.utils.BehaviorUtils.modes.view) {
					automaticProtocolApprovalCheckboxBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else if (!data.automaticScoringAllowed) {
					automaticProtocolApprovalCheckboxBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					automaticProtocolApprovalCheckboxBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
				}

				return automaticProtocolApprovalCheckboxBehavior;
			}
		},
		removeModelSetBtnBehavior: {
			bind: {
				mode: '{scoringGroupTabMode}',
				modelSet: '{scoringGroupBaseData.carModelSet}',
				protocolTypeList: '{scoringGroupBaseData.protocolTypeList}',

			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (!Ext.isEmpty(data.modelSet) && Ext.isEmpty(data.protocolTypeList)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},
		scoringPointThresholdPermission: {
			bind: {
				automaticScoringAllowed: '{scoringGroupBaseData.automaticScoringAllowed}',
			},
			get: function (data) {
				return data.automaticScoringAllowed
					? BC.EnumMetadata.permissionLevel.constants.ENABLED.name
					: BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
			}
		},
	},

	data: {
		/** @param {PSAFS.protocol.scoring.ScoringGroupBaseDataOTO} data */
		scoringGroupBaseData: null,
		promoCodeSelectionType: null,
		mandantFieldPermissionLevel: null,
		selectedRecord: null,
		isScoringMatrixWarningHidden: true,
		skippedValidationMessageList: [],
	}
});