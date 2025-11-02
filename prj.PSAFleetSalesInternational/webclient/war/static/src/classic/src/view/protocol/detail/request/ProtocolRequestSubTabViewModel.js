/**
 * Protocol Request Sub Tab ViewModel
 *
 * @author priyanka.khatawate
 * @since 19-11-2020
 */
Ext.define('PSAFS.view.protocol.detail.request.ProtocolRequestSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolRequestSubTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.Store',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		protocolFinancingTypeStore: {
			type: 'bcStore',
			url: 'protocolRequest/readAvailableProtocolFinancingTypeList.json',
			model: 'BC.model.KeyValueModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					protocolRequestId: '{protocolRequestId}'
				}
			}
		},

		// "Save Change Request" dialog
		availableStateListStore: {
			type: 'bcKeyValueStore',
			model: BC.model.KeyValueOTOModel,
			proxy: {
				type: 'memory',
			}
		}
	},

	formulas: {
		protocolRequestStateChange: {
			bind: {
				permissionLevel: '{protocolRequestData.protocolRequestStateModificationPermissionLevel}'
			},
			get: function (val) {
				if (val.permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					this.getView().down('[reference=protocolRequestStateButton]').addCls('protocolRequestStateOrangeCls');
				} else {
					this.getView().down('[reference=protocolRequestStateButton]').removeCls('protocolRequestStateOrangeCls');
				}
			}
		},
		protocolRequestCarModelListTabNotification: {
			bind: '{protocolRequestData.' + PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolRequestModifiedDataMap.name + '}',
			get: function (data) {
				if (!Ext.isEmpty(data) && data[PSAFS.EnumMetadata.protocol.request.ProtocolRequestModifiedDataType.constants.PROTOCOL_CAR_MODEL_DATA.name]) {
					return 'f111@\'Font Awesome 5 Pro Solid\'';
				} else {
					return null;
				}
			}
		},
		protocolRequestDataTabNotification: {
			bind: '{protocolRequestData.' + PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolRequestModifiedDataMap.name + '}',
			get: function (data) {
				if (!Ext.isEmpty(data) && data[PSAFS.EnumMetadata.protocol.request.ProtocolRequestModifiedDataType.constants.PROTOCOL_DATA.name]) {
					return 'f111@\'Font Awesome 5 Pro Solid\'';
				} else {
					return null;
				}
			}
		},
		profitabilityStudyDataTabNotification: {
			bind: '{protocolRequestData.' + PSAFS.modelGen.protocol.request.ProtocolRequestDataOTOModel.metadata.protocolRequestModifiedDataMap.name + '}',
			get: function (data) {
				if (!Ext.isEmpty(data) && data[PSAFS.EnumMetadata.protocol.request.ProtocolRequestModifiedDataType.constants.PROFITABILITY_STUDY_DATA.name]) {
					return 'f111@\'Font Awesome 5 Pro Solid\'';
				} else {
					return null;
				}
			}
		}
	},

	data: {
		protocolRequestId: null,
		subTabTitle: null,
		transactionId: null,
		protocolRequestData: null,
		protocolControllerName: 'protocolRequest',
		onlyOpenCarModels: null,
		onlySignificantCarModels: null,
		carModelCreationPermissionLevel: null,
		carModelAddingPermissionLevel: null,
		saveChangeRequestDialogData: null,
		protocolRequestCarModelId: null,
		solicitationDependentFieldsHidden: true,
		skippedValidationMessageList: [],
		//--------------------------------------------------------
		dataCorrection: true,  //a flag that ensure that BL data will be corrected once by first loading
		gridConfig: undefined

		//selectedResponsibleUser: { id: null }
	}
});