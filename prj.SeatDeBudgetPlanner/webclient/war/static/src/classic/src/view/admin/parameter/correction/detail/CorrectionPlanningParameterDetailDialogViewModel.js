/**
 * correction Planning Parameter Detail Dialog ViewModel
 *
 * @author jaroslav.rulisek
 * @since 29.07.2021
 */
Ext.define('SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCorrectionPlanningParameterDetailDialogViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel',
		'SDBP.modelGen.admin.planning.CorrectionPlanningParameterHistoryItemOTOModel',
		'SDBP.modelGen.admin.planning.NadinActionKeyValueOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'SDBP.EnumMetadata',
		'SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel'
	],

	stores: {
		customerCategorySearchStore: {
			type: 'tree',
			proxy: {
				type: 'memory',
				reader: {
					rootProperty: function (data) {
						return data.data || data.childrenList
					}
				}
			},
			fields: [
				{
					name: 'id',
					mapping: SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel.metadata.customerCategoryId.name
				},
				{ name: 'checked', defaultValue: false }]

		},

		customerCategoryStore: {
			type: 'bcStore',
			model: BC.modelGen.KeyValueOTOModel,
			proxy: { type: 'memory' }
		},


		prCodeListSearchStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'admin/planning/getAvailablePrCodeList.json',
			proxy: {
				extraParams: {
					correctionPlanningParameterId: '{correctionPlanningParameterId}'
				}
			}
		},

		prCodeListStore: {
			type: 'bcPrimitiveValueStore',
			proxy: {
				type: 'memory',
			},
		},


		nadinActionListSearchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.admin.planning.NadinActionKeyValueOTOModel',
			url: 'admin/planning/getAvailableNadinActionList.json',
			proxy: {
				extraParams: {
					correctionPlanningParameterId: '{correctionPlanningParameterId}'
				}
			}
		},

		nadinActionListStore: {
			type: 'bcKeyValueStore',
			model: 'SDBP.modelGen.admin.planning.NadinActionKeyValueOTOModel',
			proxy: {
				type: 'memory',
			}
		},

		correctionPlanningHistoryGridStore: {
			type: 'bcGridStore',
			url: 'admin/planning/readCorrectionPlanningParameterHistoryList.json',
			model: 'SDBP.modelGen.admin.planning.CorrectionPlanningParameterHistoryItemOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					correctionPlanningParameterId: '{correctionPlanningParameterId}'
				}
			}
		},

		includedCarModelPatternListStore: {
			type: 'bcPrimitiveValueStore',
			proxy: {
				type: 'memory',
			},
		},
		excludedCarModelPatternListStore: {
			type: 'bcPrimitiveValueStore',
			proxy: {
				type: 'memory',
			},
		}

	},

	planningParameterTypeText: function (planningParameterType) {
		switch (planningParameterType) {
			case SDBP.EnumMetadata.planning.parameter.PlanningParameterType.constants.TRANSIT.name: //Transitdauer
				return SDBP.i18n.text.CorrectionPlanningParameterDetailDialog.planningParameterType.TRANSIT;
			case SDBP.EnumMetadata.planning.parameter.PlanningParameterType.constants.TRANSIT_TO_DEALER.name: //Transportdauer
				return SDBP.i18n.text.CorrectionPlanningParameterDetailDialog.planningParameterType.TRANSIT_TO_DEALER;
			case SDBP.EnumMetadata.planning.parameter.PlanningParameterType.constants.TRANSSHIP.name: //Standzeit Zielbahnhof
				return SDBP.i18n.text.CorrectionPlanningParameterDetailDialog.planningParameterType.TRANSSHIP;
			case SDBP.EnumMetadata.planning.parameter.PlanningParameterType.constants.STOCK.name: //Standzeit HLB
				return SDBP.i18n.text.CorrectionPlanningParameterDetailDialog.planningParameterType.STOCK;
		}

		return '';
	},

	formulas: {
		mbBtnDelete: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.correctionPlanningParameterDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		mbBtnEdit: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.correctionPlanningParameterModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		mbBtnCopy: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.correctionPlanningParameterCreationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		validSinceLabel: {
			bind: '{detailData.' + SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.parameterType.name + '}',
			get: function (value) {
				const label = SDBP.i18n.text.GULTIG_VON,
					note = this.planningParameterTypeText(value);
				return label + (note
					? '(' + note + ')'
					: '');
			}
		},

		validUntilLabel: {
			bind: '{detailData.' + SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.parameterType.name + '}',
			get: function (value) {
				const label = SDBP.i18n.text.GULTIG_BIS,
					note = this.planningParameterTypeText(value);
				return label + (note
					? '(' + note + ')'
					: '');
			}
		},


		nadinActionMultiselectorBehavior: {
			bind: '{detailData.parameterDiscriminator}',
			get: function (value) {
				return (BC.utils.RecordUtils.idOf(value) === SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.constants.NADIN_ACTION.name)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},
		customerCategoryMultiselectorBehavior: {
			bind: '{detailData.parameterDiscriminator}',
			get: function (value) {
				return (BC.utils.RecordUtils.idOf(value) === SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.constants.CUSTOMER_CATEGORY.name)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},
		prCodeCodeMultiselectorBehavior: {
			bind: '{detailData.parameterDiscriminator}',
			get: function (value) {
				return (BC.utils.RecordUtils.idOf(value) === SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.constants.PR_CODE.name)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},
		carModelConditionBehavior: {
			bind: '{detailData.parameterDiscriminator}',
			get: function (value) {
				return (BC.utils.RecordUtils.idOf(value) === SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.constants.CAR_MODEL.name)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		patternAddBehavior: {
			bind: {
				modelCodeMask: '{modelCodeMask}',
				modelExtensionCodeMask: '{modelExtensionCodeMask}',
				dialogMode: '{dialogMode}',
			},
			get: function (value) {
				if (value.dialogMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (!value.modelCodeMask && !value.modelExtensionCodeMask) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		},

		includePatternRemoveBehavior: {
			bind: {
				selection: '{includedCarModelPatternSelection}',
				dialogMode: '{dialogMode}',
			},
			get: function (value) {
				if (value.dialogMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (!value.selection) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		},


		excludePatternRemoveBehavior: {
			bind: {
				selection: '{excludedCarModelPatternSelection}',
				dialogMode: '{dialogMode}',
			},
			get: function (value) {
				if (value.dialogMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (!value.selection) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		},
	},

	data: {
		/** @type {SDBP.admin.planning.CorrectionPlanningParameterDetailOTO | null} */
		detailData: null,
		dialogMode: null,
		correctionPlanningParameterId: null,
		correctionPlanningParameterDeletionPermissionLevel: null,
		correctionPlanningParameterModificationPermissionLevel: null,
		correctionInDaysMultiplikator: { text: '+', id: 1 },
		validSinceOrig: undefined,
		validUntilOrig: undefined,
		modelCodeMask: null,
		modelExtensionCodeMask: null,
		includedCarModelPatternSelection: null,
		excludedCarModelPatternSelection: null
	}
});