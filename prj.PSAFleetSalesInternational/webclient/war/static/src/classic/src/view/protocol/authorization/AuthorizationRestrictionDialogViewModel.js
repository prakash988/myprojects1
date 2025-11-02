/**
 * Authorization Discount Dialog View Model
 *
 * @author bretislav.kindl
 * @since 22.10.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationRestrictionDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsAuthorizationRestrictionDialogViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionHistoryBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'authorization/readProtocolAuthorizationRestrictionHistoryBrowseView.json',
			model: 'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationRestrictionHistoryBrowseViewOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					protocolAuthorizationRestrictionId: '{dialogData.protocolAuthorizationRestrictionId}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			tContext: '{tContext}'
		}
	},

	formulas: {
		restrictionFieldLabel: {
			bind: {
				dialogData: '{dialogData}',
				protocolAuthorizationType: '{protocolAuthorizationType}'
			},
			get: function (data) {
				let outString = PSAFS.i18n.text.protocol.authorization.AuthorizationDiscountDialogViewModel.field.RESTRICTION;
				if (Ext.isEmpty(data.dialogData) || !data.dialogData.hasOwnProperty('restrictionValueType') || !data.dialogData.restrictionValueType.hasOwnProperty('id')) {
					return outString;
				}
				if (data.protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.MARGIN.name) {
					outString = PSAFS.i18n.text.protocol.authorization.AuthorizationDiscountDialogViewModel.field.MARGIN;
				} else if (data.protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name) {
					outString = PSAFS.i18n.text.protocol.authorization.AuthorizationDiscountDialogViewModel.field.DISCOUNT1;
				}
				if (data.dialogData.restrictionValueType.id === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationRestrictionValueType.constants.AMOUNT.name) {
					outString = outString + PSAFS.i18n.text.protocol.authorization.AuthorizationDiscountDialogViewModel.field.IN + data.dialogData.currencySymbol;
				} else if (data.dialogData.restrictionValueType.id === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationRestrictionValueType.constants.PERCENTAGE.name) {
					outString = outString + PSAFS.i18n.text.protocol.authorization.AuthorizationDiscountDialogViewModel.field.IN + '%';
				}
				return outString;
			}
		},

		title: {
			bind: '{protocolAuthorizationType}',
			get: function (mode) {
				if (!Ext.isEmpty(mode)) {
					if (mode === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name) {
						return PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.UPDATE_DISCOUNT_HISTORY1;
					} else if (mode === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.MARGIN.name) {
						return PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.UPDATE_MARGIN_HISTORY;
					}
				}
				return PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.title.UPDATE_HISTORY;
			}
		},

		restrictionValueTypeLabel: {
			bind: '{protocolAuthorizationType}',
			get: function (protocolAuthorizationType) {
				if (protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name) {
					return PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.field.restrictionValueType.DISCOUNT_TYPE;
				} else if (protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.MARGIN.name) {
					return PSAFS.i18n.text.protocol.authorization.AuthorizationRestrictionDialog.field.restrictionValueType.MARGIN_TYPE;
				}
				return '';
			}
		}
	},

	data: {
		gridConfig: null,
		dialogData: null,
		protocolAuthorizationType: null,
		summaryRecordFlag: false,
		dialogMode: BC.utils.BehaviorUtils.modes.view
	}
});