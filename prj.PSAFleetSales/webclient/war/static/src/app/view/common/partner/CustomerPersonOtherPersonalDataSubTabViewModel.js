/**
 * CustomerPersonOtherPersonalDataSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonOtherPersonalDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPersonOtherPersonalDataSubTabViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel'
	],

	stores: {
		emailSupportTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		consentTitleModeBehavior: function (get) {
			var mode = get('dialogMode'),
				consentToPersonalDataProcessingType = get('dialogRecord.consentToPersonalDataProcessingType'),
				consentToPersonalDataProcessingTypeId = Ext.isObject(consentToPersonalDataProcessingType) ?
					consentToPersonalDataProcessingType.id : consentToPersonalDataProcessingType;

			if (consentToPersonalDataProcessingTypeId === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name && mode === BC.utils.BehaviorUtils.modes.view) {
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}
			else {
				return BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}
		},

		isHidden: function (get) {
			var mode = get('dialogMode'),
				consentToPersonalDataProcessingType = get('dialogRecord.consentToPersonalDataProcessingType'),
				consentToPersonalDataProcessingTypeId = Ext.isObject(consentToPersonalDataProcessingType) ?
					consentToPersonalDataProcessingType.id : consentToPersonalDataProcessingType;

			return mode === BC.utils.BehaviorUtils.modes.view && consentToPersonalDataProcessingTypeId === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name
		},

		consentViewBehavior: function (get) {
			var mode = get('dialogMode'),
				consentToPersonalDataProcessingType = get('dialogRecord.consentToPersonalDataProcessingType'),
				consentToPersonalDataProcessingTypeId = Ext.isObject(consentToPersonalDataProcessingType) ?
					consentToPersonalDataProcessingType.id : consentToPersonalDataProcessingType;

			if(!Ext.isEmpty(consentToPersonalDataProcessingTypeId)){
				if (mode === BC.utils.BehaviorUtils.modes.view && consentToPersonalDataProcessingTypeId === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				else if(mode === BC.utils.BehaviorUtils.modes.view){
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				else{
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
			}
		}
	},

	data: {
		personalData: null,
		selectedSupportType: null,
		noEmailReasonModeBehavior: null,
		emailSupportTypeModeBehavior: null,
		consentMessageModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
		isActiveModeBehavior: null,
		isMainModeBehavior: null
	}
});