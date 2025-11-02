/**
 * Potential Volume Plan Section SubTab View Model
 *
 * @author solan
 * @since 14-Oct-21
 */

Ext.define('SDBP.view.planning.volume.potential.section.PotentialVolumePlanSectionSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPotentialVolumePlanSectionSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.model.KeyValueModel',
		'BC.model.PrimitiveValueModel',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'SDBP.EnumMetadata',
		'SDBP.i18n'
	],

	uses: [
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel',
		'SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel'
	],

	stores: {
		carModelListStore: {
			type: 'bcGridStore',
			model: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel,
			grouper: {
				property: 'carBrand',
				groupFn: function(val) {
					return val.get('carBrand').id;
				}
			},
		},
		importerArrivalComboStore: {
			type: 'bcStore',
			proxy: {
				type: 'memory',
			}
		},
		stockArrivalComboStore: {
			type: 'bcStore',
			proxy: {
				type: 'memory',
			}
		},

		nadinActionListStore: {
			type: 'bcPrimitiveValueStore',
			proxy: {
				type: 'memory',
			}
		},

		nadinActionListSearchStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			model: 'BC.model.PrimitiveValueModel',
			autoLoad: false,
			url: 'potentialVolume/getAvailableNadinActionList.json',
			proxy: {
				extraParams: {
					potentialVolumePlanId: '{potentialVolumePlanId}'
				}
			}
		},

		customerCategoryStore: {
			type: 'bcStore',
			proxy: {
				type: 'memory'
			}
		},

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
				{ name: 'checked', defaultValue: false }
			]
		},

		sellingDealerSearchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'potentialVolume/getAvailableDealerList.json',
			model: 'BC.model.KeyValueModel',
			autoLoad: false,
			proxy: {
				extraParams: {
					potentialVolumePlanId: '{potentialVolumePlanId}'
				}
			}
		},

		supplierDealerSearchStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'potentialVolume/getAvailableDealerList.json',
			model: 'BC.model.KeyValueModel',
			autoLoad: false,
			proxy: {
				extraParams: {
					potentialVolumePlanId: '{potentialVolumePlanId}'
				}
			}
		},
	},

	formulas: {
		tabTitle: {
			bind: '{slaveTabTitle}',
			get: function (value) {
				return (value)
					? value
					: SDBP.i18n.text.view.planning.volume.potential.section.TITLE;
			}
		},
		potentialVolumePlanSectionModificationModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'sectionData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel.metadata.potentialVolumePlanningSectionModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		potentialVolumePlanSectionDeletionModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'sectionData.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel.metadata.potentialVolumePlanningSectionDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		importerArrivalDateHidden: {
			bind: '{importerArrivalDateCondition}',
			/** @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTO} value */
			get: function (value) {
				let result = true;
				if (value && value.conditionModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					result = false;
				}
				return result
			}
		},
		stockArrivalDateHidden: {
			bind: '{stockArrivalDateCondition}',
			/** @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTO} value */
			get: function (value) {
				let result = true;
				if (value && value.conditionModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					result = false;
				}
				return result
			}
		},
		nadinActionMultiSelectorHidden: {
			bind: '{sectionData.planningSectionConditions.nadinActionCondition}',
			/** @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionConditionOTO} value */
			get: function (value) {
				let result = true;
				if (value && value.conditionModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					result = false;
				}
				return result
			}
		},
		customerCategoryMultiSelectorHidden: {
			bind: '{sectionData.planningSectionConditions.customerCategoryCondition}',
			/** @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionConditionOTO} value */
			get: function (value) {
				let result = true;
				if (value && value.conditionModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					result = false;
				}
				return result
			}
		},
		sellingDealerMultiSelectorHidden: {
			bind: '{sectionData.planningSectionConditions.sellingDealerCondition}',
			/** @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionConditionOTO} value */
			get: function (value) {
				let result = true;
				if (value && value.conditionModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					result = false;
				}
				return result
			}
		},
		supplierDealerMultiSelectorHidden: {
			bind: '{sectionData.planningSectionConditions.supplierDealerCondition}',
			/** @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionConditionOTO} value */
			get: function (value) {
				let result = true;
				if (value && value.conditionModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					result = false;
				}
				return result
			}
		},
		customerMultiSelectorBehavior: {
			bind: {
				customerCategoryCondition: '{sectionData.planningSectionConditions.customerCategoryCondition.'+ SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.assignmentType.name +'}',
				subTabMode: '{slaveTabMode}'
			},
			get: function (value) {
				let result = BC.utils.BehaviorUtils.behaviors.DISABLED;
				if (value.subTabMode !== BC.utils.BehaviorUtils.modes.view) {
					if(value.customerCategoryCondition && value.customerCategoryCondition.id !== SDBP.EnumMetadata.common.ConditionAssignmentType.constants.IGNORE.name) {
						result = BC.utils.BehaviorUtils.behaviors.ENABLED
					}
				}
				return result
			}
		},
		nadinMultiSelectorBehavior: {
			bind: {
				customerCategoryCondition: '{sectionData.planningSectionConditions.nadinActionCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.assignmentType.name + '}',
				subTabMode: '{slaveTabMode}'
			},
			get: function (value) {
				let result = BC.utils.BehaviorUtils.behaviors.DISABLED;
				if (value.subTabMode !== BC.utils.BehaviorUtils.modes.view) {
					if (value.customerCategoryCondition && value.customerCategoryCondition.id !== SDBP.EnumMetadata.common.ConditionAssignmentType.constants.IGNORE.name) {
						result = BC.utils.BehaviorUtils.behaviors.ENABLED
					}
				}

				return result
			}
		},
		sellingDealerMultiSelectorBehavior: {
			bind: {
				sellingDealerCondition: '{sectionData.planningSectionConditions.sellingDealerCondition.'+ SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.assignmentType.name +'}',
				subTabMode: '{slaveTabMode}'
			},
			get: function (value) {
				let result = BC.utils.BehaviorUtils.behaviors.DISABLED;
				if (value.subTabMode !== BC.utils.BehaviorUtils.modes.view) {
					if (value.sellingDealerCondition && value.sellingDealerCondition.id !== SDBP.EnumMetadata.common.ConditionAssignmentType.constants.IGNORE.name) {
						result = BC.utils.BehaviorUtils.behaviors.ENABLED
					}
				}

				return result
			}
		},
		supplierDealerMultiSelectorBehavior: {
			bind: {
				supplierDealerCondition: '{sectionData.planningSectionConditions.supplierDealerCondition.'+ SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.assignmentType.name +'}',
				subTabMode: '{slaveTabMode}'
			},
			get: function (value) {
				let result = BC.utils.BehaviorUtils.behaviors.DISABLED;
				if (value.subTabMode !== BC.utils.BehaviorUtils.modes.view) {
					if(value.supplierDealerCondition && value.supplierDealerCondition.id !== SDBP.EnumMetadata.common.ConditionAssignmentType.constants.IGNORE.name) {
						result = BC.utils.BehaviorUtils.behaviors.ENABLED
					}
				}

				return result
			}
		},
	},

	/**
	 * @returns {boolean}
	 */
	isCreateMode: function () {
		return (this.get('slaveTabMode') === BC.utils.BehaviorUtils.modes.create);
	},

	data: {
		/** @type {SDBP.planning.volume.potential.PotentialVolumePlanningSectionDataOTO} */
		sectionData: null,
		slaveTabTitle: null,
		slaveTabMode: BC.utils.BehaviorUtils.modes.view,
		planningSectionConditions: null,
		importerArrivalDateCondition: null,
		stockArrivalDateCondition: null,
		customerCategoryCondition: null,
	}
});
