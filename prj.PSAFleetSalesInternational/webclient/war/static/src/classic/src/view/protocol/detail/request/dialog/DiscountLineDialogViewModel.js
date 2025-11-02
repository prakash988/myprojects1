/**
 * Discount Line Dialog ViewModel
 *
 * @author priyanka.khatawate
 * @since 07-12-2020
 */
Ext.define('PSAFS.view.protocol.detail.request.dialog.DiscountLineDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsDiscountLineDialogViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel'
	],

	stores: {
		availableStateListStore: {
			type: 'bcKeyValueStore',
			model: BC.model.KeyValueOTOModel,
			proxy: {
				type: 'memory',
			},
		}


	},
	formulas: {
		conflictSolutionTypePermission: {
			bind: '{ProtocolRequestCarModelDetailData.systemInfo}',
			get: function (val) {
				if (Ext.isEmpty(val)) {
					return BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				} else {
					return val.conflictSolutionTypePermissionLevel;
				}
			}
		},

		systemInfo: {
			bind: '{ProtocolRequestCarModelDetailData}',
			get: function (data) {
				if (!data) {
					return '';
				}
				const systemInfo = data.systemInfo,
					view = this.getView(),
					systemInfoBoxReference = view.lookupReference('systemInfoBoxReference');
				if (systemInfo === null) {
					systemInfoBoxReference.setHidden(true);
					view.lookupReference('systemInfoNull').setHidden(false);
					return '-';
				} else {
					view.lookupReference('systemInfoNull').setHidden(true);
					systemInfoBoxReference.setHidden(false);
				}
			}
		},

		infoMessageList: {
			bind: '{ProtocolRequestCarModelDetailData.systemInfo}',
			get: function (systemInfo) {
				if (!systemInfo) {
					return '';
				}
				if (Ext.isArray(systemInfo.infoMessageList)) {
					let htmlString = "";
					const infoMessageList = systemInfo.infoMessageList;
					for (let i = 0; i < infoMessageList.length; i++) {
						htmlString += infoMessageList[i];
						htmlString += '<br>'
					}
					return htmlString;
				}
			}
		},

		conflictMessageList: {
			bind: '{ProtocolRequestCarModelDetailData.systemInfo}',
			get: function (systemInfo) {
				if (!systemInfo) {
					return '';
				}
				if (Ext.isArray(systemInfo.conflictMessageList) && systemInfo.conflictMessageList.length) {
					let htmlString = '<br><strong>' + PSAFS.i18n.text.view.protocol.detail.request.dialog.DiscountLineDialog.CONFLICTMESSAGE + ':</strong></br>';
					const conflictMessageList = systemInfo.conflictMessageList;
					for (let i = 0; i < conflictMessageList.length; i++) {
						htmlString += conflictMessageList[i];
						htmlString += '<br>'
					}
					return htmlString;
				}
			}
		},

		validSinceButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.validSincePermissionLevel.name,
			'ProtocolRequestCarModelDetailData'
		),

		validSinceFieldWidth: {
			bind: '{ProtocolRequestCarModelDetailData.validSincePermissionLevel}',
			get: function (permission) {
				return (permission === 'HIDDEN')
					? 260
					: 160;
			}
		},

		validUntilFieldStyle: {
			bind: '{ProtocolRequestCarModelDetailData.validUntilWarning}',
			get: function (validUntilWarning) {
				return (validUntilWarning)
					? 'color: red; font-weight: bold;'
					: '';
			}
		},

		conflictSolutionMessage: {
			bind: '{conflictSolutionType}',
			get: function (conflictSolutionType) {
				if (conflictSolutionType === PSAFS.EnumMetadata.protocol.request.ProtocolRequestCarModelConflictSolutionType.constants.MERGE.name) {
					return PSAFS.i18n.text.____ALL_FOLLOWING_DISCOUNTS_WILL_BE_OVERWRITTEN_BY_THIS_NEW_DISCOUNT_REQUEST;
				}
				if (conflictSolutionType === PSAFS.EnumMetadata.protocol.request.ProtocolRequestCarModelConflictSolutionType.constants.FIT_IN.name) {
					return PSAFS.i18n.text.discountLineDialog.conflictSolutionType.FIT_INFO_MESSAGE;
				}
				return null;
			}
		},

		followupCarModelTooltip: {
			bind: {
				carModelCode: '{ProtocolRequestCarModelDetailData.' + PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.carModelCode.name + '}',
				followupCarModelCode: '{ProtocolRequestCarModelDetailData.' + PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.followupCarModelCode.name + '}'
			},
			get: function (data) {
				if (!data) {
					return;
				}
				return Ext.String.format(PSAFS.i18n.text.view.protocol.detail.request.dialog.DiscountLineDialog.msg.FOLLOWUPCARMODEL, data.carModelCode, data.followupCarModelCode);
			}
		},

		currentDealerRestMarginAmountFieldLabel: {
			bind: '{ProtocolRequestCarModelDetailData.' + PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.currencySymbol.name + '}',
			get: function (currencyCode) {
				return Ext.String.format(PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialog.CURRENTDELAERRESTMARGINAMOUNT1, currencyCode);
			}
		},

		requestedDealerRestMarginAmountFieldLabel: {
			bind: '{ProtocolRequestCarModelDetailData.' + PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.currencySymbol.name + '}',
			get: function (currencyCode) {
				return Ext.String.format(PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialog.REQUESTEDDELAERRESTMARGINAMOUNT1, currencyCode);
			}
		},

		carModelDataValue: {
			bind: {
				carModelVersionDataChanged: '{ProtocolRequestCarModelDetailData.' + PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.carModelVersionDataChanged.name + '}',
				carModelOptionDataChanged: '{ProtocolRequestCarModelDetailData.' + PSAFS.modelGen.protocol.request.ProtocolRequestCarModelDetailOTOModel.metadata.carModelOptionDataChanged.name + '}'
			},
			get: function (data) {
				if (data.carModelVersionDataChanged && data.carModelOptionDataChanged) {
					return PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialogViewModel.carModelVersionDataValue.lcdvAndOptions.TEXT;
				} else if (data.carModelVersionDataChanged) {
					return PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialogViewModel.carModelVersionDataValue.lcdv.TEXT;
				} else if (data.carModelOptionDataChanged) {
					return PSAFS.i18n.text.protocol.detail.request.dialog.DiscountLineDialogViewModel.carModelVersionDataValue.options.TEXT;
				} else {
					return '';
				}
			}
		}
	},

	data: {
		ProtocolRequestCarModelDetailData: null,
		conflictSolutionType: null
	}

});