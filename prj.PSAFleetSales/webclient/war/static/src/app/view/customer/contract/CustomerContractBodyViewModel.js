/**
 * Customer Contract-Body ViewModel
 *
 * @author petr.darbujan
 * @since 12.04.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractBodyViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerContractBodyViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.ComponentConstants',
		'Ext.data.proxy.Memory'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.model.customer.contract.CustomerContractStateModel',
		'PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractPeriodOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractSpecialBonusOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractTypeOTOModel'
	],

	stores: {
		contractTypeStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableCustomerContractTypeList.json',
			model: PSAFS.modelGen.customer.contract.CustomerContractTypeOTOModel,
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					//query: null,
					dealerId: '{contractDetail.dealerId}',
					customerId: '{contractDetail.customerId}',
					validSince: '{contractDetail.validSince}',
					mandantContext: '{mandantContext}'
				}
			}
		},

		contractStateStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableCustomerContractStateList.json',
			model: PSAFS.model.customer.contract.CustomerContractStateModel,
			tContext: '{tContext}',
			proxy: {
				reader: {
					listeners: {
						responsedata: function (reader, result) {
							/** @type {PSAFS.customer.contract.CustomerContractStateOTO[] / BC.KeyValueOTO} */
							var data = result.data;

							if (result.success && data) {
								for (var i = 0; i < data.length; i++) {
									if (data[i].contractState) {
										data[i].id = data[i].contractState.id;
										data[i].text = data[i].contractState.text;
									}
								}
							}
						}
					}
				}
			}
		},

		responsibleUserRoleStore: {
			type: 'bcStore',
			model: BC.modelGen.KeyValueOTOModel,
			proxy: { type: 'memory' },
			tContext: '{tContext}'
		},

		contractExtensionTypeStore: {
			type: 'bcStore',
			model: BC.modelGen.KeyValueOTOModel,
			proxy: { type: 'memory' },
			tContext: '{tContext}'
		},

		advertisingSubsidyListStore: {
			type: 'bcStore',
			model: PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel,
			proxy: { type: 'memory' },
			tContext: '{tContext}'
		},

		// Bonus ==========================================================================

		carModelBonusListStore: {
			type: 'bcStore',
			remoteSort: false,
			remoteFilter: false,
			model: PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel,
			proxy: { type: 'memory' },
			listeners: {
				datachanged: 'carModelBonusStoreDataChange'
			}
		},

		contractPeriodStore: {
			type: 'bcStore',
			proxy: { type: 'memory' },
			remoteSort: false,
			remoteFilter: false,
			model: PSAFS.modelGen.customer.contract.CustomerContractPeriodOTOModel
		},

		specialBonusStore: {
			type: 'bcStore',
			proxy: { type: 'memory' },
			remoteSort: false,
			remoteFilter: false,
			model: PSAFS.modelGen.customer.contract.CustomerContractSpecialBonusOTOModel
		},

		carModelStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readAvailableCarModelList.json',
			proxy: {
				extraParams: '{carModelStoreParams}',
				/* HPTASK simon.kohout 01.03.2019 13:49 PSAFS-1240 - remove when the default action is changed to the POST  */
				actionMethods: {
					create: 'GET',
					read: 'POST',
					update: 'GET',
					destroy: 'GET'
				}
			}
		}

	},

	formulas: {

		carModelStoreParams: {
			bind: {
				onlyOpenCarModels: '{onlyOpenCarModels}',
				onlySignificantCarModels: '{onlySignificantCarModels}',
				customerContractConditionId: '{contractBonus.customerContractConditionId}',
				customerContractPeriodId: '{customerContractPeriodId}',
				excludedCustomerContractCarModelConditionIdList: '{excludedCustomerContractCarModelConditionIdList}',
				mandantContext: '{mandantContext}'
			},
			get: function (params) {
				if (params.customerContractPeriodId === 'NEW' || params.customerContractPeriodId === 'SPLIT') {
					params.customerContractPeriodId = null;
				}
				return BC.utils.RequestUtils.encodeRequestParams(params);
			}
		},

		untilDateMinValue: {
			bind: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validSince.name + '}',
			get: function (validSince) {
				var d;
				if (Ext.isString(validSince)) {
					d = Ext.Date.parse(validSince, BC.utils.ComponentConstants.dateFormat.dateTime)
				} else {
					d = (validSince) ? new Date(validSince) : new Date();
				}
				d.setDate(d.getDate() + 1);
				return d;
			}
		},

		untilDateMaxValue: {
			bind: {
				validSince: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validSince.name + '}',
				maxDuration: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.maximalCustomerContractDurationInDays.name + '}'
			},
			get: function (data) {
				var d = null;
				if (data.maxDuration) {
					if (Ext.isString(data.validSince)) {
						d = Ext.Date.parse(data.validSince, BC.utils.ComponentConstants.dateFormat.dateTime)
					} else {
						d = (data.validSince) ? new Date(data.validSince) : new Date();
					}
					d.setTime(d.getTime() + (1000 * 3600 * 24 * data.maxDuration));
				}
				return d;
			}
		},

		contractStatusInfo: {
			bind: {
				user: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractStateChangedByUserName.name + '}',
				date: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractStateChangedAt.name + '}'
			},
			get: function (data) {
				var r = '';
				if (data.user || data.date) {
					r += '(' + (data.user || '');
					if (data.user && data.date) {
						r += ' / ';
					}
					r += (data.date || '') + ')';
				}
				return r;
			}
		},

		mbValidSince: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validSinceModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		mbValidUntil: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validUntilModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		mbContractType: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractTypeModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		contractStateBehavior: {
			bind: {
				mode: '{subTabMode}',  //located in the parent
				validSince: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validSince.name + '}',
				validUntil: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validUntil.name + '}',
				contractType: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractType.name + '}',
				modificationPermission: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractStateModificationPermissionLevel.name + '}'
			},
			get: function (b) {
				return (b.mode === BC.utils.BehaviorUtils.modes.view || b.modificationPermission !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: (b.validSince && b.validUntil && b.contractType)
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		responsibleUserRoleBehavior: {
			bind: {
				mode: '{subTabMode}',  //located in the parent
				contractState: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractState.name + '}',
				modificationPermission: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.responsibleUserRoleModificationPermissionLevel.name + '}'
			},
			get: function (b) {
				return (b.mode === BC.utils.BehaviorUtils.modes.view || b.modificationPermission !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: (b.contractState)
						//? BC.utils.BehaviorUtils.behaviors.ENABLED
						? ((b.contractState.isModel && b.contractState.get('availableResponsibleUserRoleList').length === 0) || (b.contractState.availableResponsibleUserRoleList && b.contractState.availableResponsibleUserRoleList.length === 0))
							? BC.utils.BehaviorUtils.behaviors.DISABLED
							: BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},


		mbContractExtensionType: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractExtensionTypeModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		mbComment: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.commentModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		mbInternalComment: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.internalCommentModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),


		mbCertificateSubsidiaries: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.certificateSubsidiariesFlagModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		mbCertificateEmployee: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.certificateEmployeeFlagModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		mbAppendixA: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.appendixAFlagModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		/** Employee Certificate ====================================================================================== */

		employeeCertificateContainerHidden: {
			bind: {
				permission: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.maximalEmployeeCertificateCountModificationPermissionLevel.name + '}'
			},
			get: function (data) {
				return (data.permission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name);
			}
		},

		maximalEmployeeCertificateCountModeBehavior: {
			bind: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.maximalEmployeeCertificateCountModificationPermissionLevel.name + '}',
			get: function (permission) {
				return BC.utils.BehaviorUtils.isEnabled(permission)
					? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
			}
		},

		/** WKZ ====================================================================================== */

		advertisingSubsidyContainerVisible: {
			bind: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyDataModificationPermissionLevel.name + '}',
			get: function (permission) {
				return (permission !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name);
			}
		},

		wkzAdvertisingSubsidyFieldsBehavior: {
			bind: {
				mode: '{subTabMode}',  //located in the parent
				advertisingSubsidyDataModificationPermissionLevel: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyDataModificationPermissionLevel.name + '}'
			},
			get: function (data) {
				return (data.mode === BC.utils.BehaviorUtils.modes.view || data.advertisingSubsidyDataModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
		},

		wkzFieldsBehavior: {
			bind: {
				mode: '{subTabMode}',  //located in the parent
				advertisingSubsidy: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidy.name + '}',
				advertisingSubsidyDataModificationPermissionLevel: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyDataModificationPermissionLevel.name + '}'
			},
			get: function (data) {
				return (data.mode === BC.utils.BehaviorUtils.modes.view || data.advertisingSubsidyDataModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: (data.advertisingSubsidy === true)
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		wkzGlobalAdvertisingSubsidyBehavior: {
			bind: {
				mode: '{subTabMode}',  //located in the parent
				advertisingSubsidy: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidy.name + '}',
				advertisingSubsidyAssignmentType: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name + '}'
			},
			get: function (data) {
				return (data.mode === BC.utils.BehaviorUtils.modes.view)
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: (data.advertisingSubsidy === true && Ext.isObject(data.advertisingSubsidyAssignmentType) && data.advertisingSubsidyAssignmentType.id === PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.ALL_CAR_MODELS.name)
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		advertisingSubsidyTypeDescription: {
			bind: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyType.name + '}',
			get: function (advertisingSubsidyType) {
				return Ext.isObject(advertisingSubsidyType)
					? (advertisingSubsidyType.id === PSAFS.EnumMetadata.customer.CustomerContractAdvertisingSubsidyType.constants.EURO.name)
						? PSAFS.i18n.text.common.field.label.EURO
						: PSAFS.i18n.text.common.field.label.PERCENTAGE
					: '';
			}
		},


		wkzGridBehavior: {
			bind: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name + '}',
			get: function (advertisingSubsidyAssignmentType) {
				return (Ext.isObject(advertisingSubsidyAssignmentType) && advertisingSubsidyAssignmentType.id === PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		wkzNewStepButtonBehavior: {
			bind: {
				mode: '{subTabMode}',  //located in the parent
				advertisingSubsidy: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidy.name + '}',
				advertisingSubsidyAssignmentType: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name + '}',
				advertisingSubsidyDataModificationPermissionLevel: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyDataModificationPermissionLevel.name + '}'
			},
			get: function (data) {
				return (data.mode === BC.utils.BehaviorUtils.modes.view || data.advertisingSubsidyDataModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.HIDDEN
					: (data.advertisingSubsidy === true && data.advertisingSubsidyAssignmentType && data.advertisingSubsidyAssignmentType.id === PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name)
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		wkzDeleteStepButtonBehavior: {
			bind: {
				mode: '{subTabMode}',  //located in the parent
				advertisingSubsidy: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidy.name + '}',
				advertisingSubsidyAssignmentType: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name + '}',
				advertisingSubsidyDataModificationPermissionLevel: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyDataModificationPermissionLevel.name + '}',
				wkzGridSelection: '{wkzGridSelection}'
			},
			get: function (data) {
				return (data.mode === BC.utils.BehaviorUtils.modes.view || data.advertisingSubsidyDataModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.HIDDEN
					: (data.advertisingSubsidy === true && data.wkzGridSelection && data.advertisingSubsidyAssignmentType && data.advertisingSubsidyAssignmentType.id === PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name)
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		wkzAdvertisingSubsidyColumnText: {
			bind: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyType.name + '}',
			get: function (advertisingSubsidyType) {
				var text = PSAFS.i18n.text.customer.contract.grid.ADVERTISING_SUBSIDY + ' ';
				return (!Ext.isObject(advertisingSubsidyType))
					? text
					: (advertisingSubsidyType.id === PSAFS.EnumMetadata.customer.CustomerContractAdvertisingSubsidyType.constants.PERCENTAGE.name)
						? (text + PSAFS.i18n.text.common.field.label.INPERCENTAGE)
						: (text + PSAFS.i18n.text.common.field.label.INEURO);
			}
		},

		/** Reports ====================================================================================== */

		reportsFieldSetModeBehavior: {
			bind: '{contractDetail}',
			/** @param {PSAFS.customer.contract.CustomerContractDetailOTO} contractDetail */
			get: function (contractDetail) {
				return Ext.isEmpty(contractDetail)
					? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
					: (contractDetail.customerContractAppendix1ReportGenerationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ||
						BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractAppendixAReportGenerationPermissionLevel ||
						BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractAppendixBReportGenerationPermissionLevel ||
						BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractReportGenerationPermissionLevel ||
						BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractBonusReportGenerationPermissionLevel ||
						BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractFleetCertificateReportGenerationPermissionLevel)
						? BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
						: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
			}
		},

		appendix1ReportBehavior: {
			bind: '{contractDetail}',
			/** @param {PSAFS.customer.contract.CustomerContractDetailOTO} contractDetail */
			get: function (contractDetail) {
				return (contractDetail && BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractAppendix1ReportGenerationPermissionLevel)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		appendixAReportBehavior: {
			bind: '{contractDetail}',
			/** @param {PSAFS.customer.contract.CustomerContractDetailOTO} contractDetail */
			get: function (contractDetail) {
				return (contractDetail && BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractAppendixAReportGenerationPermissionLevel)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		appendixBReportBehavior: {
			bind: '{contractDetail}',
			/** @param {PSAFS.customer.contract.CustomerContractDetailOTO} contractDetail */
			get: function (contractDetail) {
				return (contractDetail && BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractAppendixBReportGenerationPermissionLevel)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		reportBehavior: {
			bind: '{contractDetail}',
			/** @param {PSAFS.customer.contract.CustomerContractDetailOTO} contractDetail */
			get: function (contractDetail) {
				return (contractDetail && BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractReportGenerationPermissionLevel)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		bonusReportBehavior: {
			bind: '{contractDetail}',
			/** @param {PSAFS.customer.contract.CustomerContractDetailOTO} contractDetail */
			get: function (contractDetail) {
				return (contractDetail && BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractBonusReportGenerationPermissionLevel)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		fleetCertificateReportBehavior: {
			bind: '{contractDetail}',
			/** @param {PSAFS.customer.contract.CustomerContractDetailOTO} contractDetail */
			get: function (contractDetail) {
				return (contractDetail && BC.EnumMetadata.permissionLevel.constants.ENABLED.name === contractDetail.customerContractFleetCertificateReportGenerationPermissionLevel)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		/** Conditions  =================================================================== */

		businessCustomerNumberModeBehavior: {
			bind: '{businessCustomerNumberRequired}',
			get: function (isRequired) {
				return (isRequired)
					? BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
			}
		},

		periodEditButtonModeBehavior: function (get) {
			var subTabMode = get('subTabMode');  //located in the parent
			/** @type {PSAFS.customer.contract.CustomerContractPeriodOTO} contractPeriod */
			var contractPeriod = get('contractPeriod');

			return (subTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(contractPeriod))
				? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
				: BC.utils.BehaviorUtils.getMergedPermissionRestrictedModeBehavior(contractPeriod.customerContractPeriodModificationPermissionLevel || 'HIDDEN', BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly)
		},

		periodSplittingButtonModeBehavior: function (get) {
			var subTabMode = get('subTabMode');  //located in the parent
			var isPeriodSplit = get('isPeriodSplit');
			/** @type {PSAFS.customer.contract.CustomerContractPeriodOTO} contractPeriod */
			var contractPeriod = get('contractPeriod');

			return (subTabMode === BC.utils.BehaviorUtils.modes.view || Ext.isEmpty(contractPeriod) || isPeriodSplit)
				? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
				: BC.utils.BehaviorUtils.getMergedPermissionRestrictedModeBehavior(contractPeriod.customerContractPeriodSplittingPermissionLevel || 'HIDDEN', BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly)
		},

		conditionInfoBoxHidden: {
			bind: '{validationResultType}',
			get: function (validationResultType) {
				return !(validationResultType === PSAFS.EnumMetadata.customer.contract.CustomerContractValidationResultType.constants.NO_CUSTOMER_CONTRACT_CONDITIONS.name);
			}
		},

		// periodAddingButtonModeBehavior: function (get) {
		// 	var customerContractBonusMode = get('customerContractBonusMode');
		// 	/** @type {PSAFS.customer.contract.CustomerContractPeriodOTO} contractPeriod */
		// 	var contractPeriod = get('contractPeriod');
		//
		// 	return (customerContractBonusMode === BC.utils.BehaviorUtils.modes.view)
		// 		? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
		// 		: BC.utils.BehaviorUtils.getMergedPermissionRestrictedModeBehavior(contractPeriod.carModelAddingPermissionLevel || 'HIDDEN', BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly)
		// },

		carModelAddingModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractPeriod.' + PSAFS.modelGen.customer.contract.CustomerContractPeriodOTOModel.metadata.carModelAddingPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		),

		carModelAssignButtonModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractPeriod.' + PSAFS.modelGen.customer.contract.CustomerContractPeriodOTOModel.metadata.carModelAssigningPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		),

		carModelLabelModeBehavior: {
			bind: '{contractPeriod}',
			/** @param {PSAFS.customer.contract.CustomerContractPeriodOTO} contractPeriod */
			get: function (contractPeriod) {
				return (contractPeriod && (BC.utils.BehaviorUtils.isEnabled(contractPeriod.carModelAddingPermissionLevel) || BC.utils.BehaviorUtils.isEnabled(contractPeriod.carModelAssigningPermissionLevel)))
					? BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
					: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
			}
		},

		carModelRemovalButtonBehavior: function (get) {
			var customerContractBonusMode = get('customerContractBonusMode'),
				selectedCarModel = get('selectedCarModel'),
				carModelRemovalPermissionLevel = PSAFS.modelGen.customer.contract.CustomerContractPeriodOTOModel.metadata.carModelRemovalPermissionLevel.name;

			/** @type {PSAFS.customer.contract.CustomerContractPeriodOTO} contractPeriod */
			var contractPeriod = get('contractPeriod');

			return (customerContractBonusMode === BC.utils.BehaviorUtils.modes.view
				|| !contractPeriod || !BC.utils.BehaviorUtils.isEnabled(contractPeriod.carModelRemovalPermissionLevel))
				? BC.utils.BehaviorUtils.behaviors.HIDDEN
				: (customerContractBonusMode !== BC.utils.BehaviorUtils.modes.view && selectedCarModel && BC.utils.BehaviorUtils.isEnabled(selectedCarModel.get(carModelRemovalPermissionLevel)))
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
		},

		specialBonusContainerModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractBonus.' + PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel.metadata.viewCustomerContractSpecialBonusListPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
		),

		advertisingSubsidyColumnVisible: {
			bind: {
				advertisingSubsidySupported: '{contractBonus.' + PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel.metadata.advertisingSubsidySupported.name + '}',
				advertisingSubsidyAssignmentType: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name + '}',
				advertisingSubsidyDataModificationPermissionLevel: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyDataModificationPermissionLevel.name + '}'
			},
			get: function (data) {
				return (data.advertisingSubsidySupported === true &&
					data.advertisingSubsidyAssignmentType &&
					(Ext.isObject(data.advertisingSubsidyAssignmentType)
						? data.advertisingSubsidyAssignmentType.id !== PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name
						: data.advertisingSubsidyAssignmentType !== PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name));


			}
		},

		advertisingSubsidyStepColumnVisible: {
			bind: {
				advertisingSubsidySupported: '{contractBonus.' + PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel.metadata.advertisingSubsidySupported.name + '}',
				advertisingSubsidyAssignmentType: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name + '}',
				advertisingSubsidyDataModificationPermissionLevel: '{contractDetail.' + PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyDataModificationPermissionLevel.name + '}'
			},
			get: function (data) {
				return (data.advertisingSubsidySupported === true &&
					data.advertisingSubsidyAssignmentType &&
					(Ext.isObject(data.advertisingSubsidyAssignmentType)
						? data.advertisingSubsidyAssignmentType.id === PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name
						: data.advertisingSubsidyAssignmentType === PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name));

			}
		}
	},

	data: {

		wkzGridSelection: null,

		onlyOpenCarModels: true,
		onlySignificantCarModels: true,

		customerContractBonusMode: BC.utils.BehaviorUtils.modes.view,
		bonusColumnTitle: '',

		businessCustomerNumberRequired: false,

		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO / null} */
		contractDetail: null,

		contractPeriod: null,
		/** @type {PSAFS.customer.contract.CustomerContractBonusOTO / null} */
		contractBonus: null,

		selectedCarModel: null,

		customerContractPeriodId: null,

		/** runtime flag managing displaying of a notification msg only one time during the modification */
		moreCustomerContractConditionsAvailable: false,

		isPeriodSplit: false,

		excludedCustomerContractCarModelConditionIdList: null,

		/** @type {String/ null} item of
		 * @link {PSAFS.EnumMetadata.customer.contract.CustomerContractValidationResultType}*/
		validationResultType: null
	}
});