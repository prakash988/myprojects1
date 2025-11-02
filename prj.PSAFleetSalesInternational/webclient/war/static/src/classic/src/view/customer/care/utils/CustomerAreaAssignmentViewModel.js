/**
 * Customer Area Assignment View Model
 *
 * @author simon.kohout
 * @since 25.05.2021
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerAreaAssignmentViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerAreaAssignment',

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel',
		'PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel'
	],

	stores: {
		kamDistrictAssigmentStore: {
			type: 'bcStore',
			url: 'customer/readAvailableKamDistrictAssigmentList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				}
			}
		},
		salesAreaStore: {
			type: 'bcGridStore',
			proxy: {
				type: 'memory'
			},
			model: 'PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel'
		},
		customerClassification: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerClassificationList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					customerCareType: '{customerCareType.' + BC.ToMetadata.KeyValueOTO.fields.id.name + '}'
				}
			}
		},
	},

	formulas: {
		kamDistrictGenerationReportBehavior: {
			bind: {
				generationPermissionLevel: '{' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.kamDistrictGenerationReportPermissionLevel.name + '}',
				kamDistrictSelectionPermissionLevel: '{' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.kamDistrictSelectionPermissionLevel.name + '}',
			},
			get: function (data) {
				const generationPermissionLevel = data.generationPermissionLevel,
					kamDistrictSelectionPermissionLevel = data.kamDistrictSelectionPermissionLevel;

				if (kamDistrictSelectionPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors[kamDistrictSelectionPermissionLevel];
				}
				return BC.utils.BehaviorUtils.behaviors[generationPermissionLevel];
			}

		},

		kamFieldsHidden: {
			bind: '{' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.customerCareKamDistrictFieldsPermissionLevel.name + '}',
			get: function (permission) {
				return permission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		salesAreaFieldsHidden: {
			bind: '{' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.customerCareSalesAreaFieldsPermissionLevel.name + '}',
			get: function (permission) {
				return permission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name;
			}
		},

		kamDistrictBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.kamDistrictSelectionPermissionLevel.name
		),

		preferredKamSalesAreaBehavior: {
			bind: {
				record: '{customerAreaAssigmentData.kamDistrictAssigmentType}',
				mode: '{parentCmpMode}',
				permissionLevel: '{' + PSAFS.modelGen.customer.CustomerAreaAssigmentOTOModel.metadata.preferredKamDistrictSelectionPermissionLevel.name + '}'
			},
			get: function (data) {
				var behavior = {
						visible: true,
						disabled: false
					}, id,
					permissionLevel = data.permissionLevel;

				if (permissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors[permissionLevel];
				}

				data.record = data.record || {};
				id = data.record.id ? data.record.id : data.record;


				if (id === PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.MANUALLY.name) {
					behavior.disabled = false;
				} else {
					behavior.disabled = true;
					this.set('customerAreaAssigmentData.preferredKamDistrict', null);
				}

				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					behavior.disabled = true;
				}

				return behavior;
			}
		},

		kamUserLabel: function (get) {
			return (get('internationalCustomer'))
				? PSAFS.i18n.text.IKAM
				: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER
		}
	},

	data: {
		customerAreaAssigmentData: null,
		customerId: null,
		customerCareType: null,
		internationalCustomer: null,
		parentCmpMode: null,
		preferredKamSalesAreaComboMB: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
		customerCareStoreCount: null,
		salesAreaRecord: null,
	}

});