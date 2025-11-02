/**
 * Dealer Detail TabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 07-12-2017
 */
Ext.define('PSAFS.view.dealer.DealerDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsDealerDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerDetailOTOModel'
	],

	formulas: {

		tabTitle: {
			bind: '{dealerRecord.' + PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.dealerNumber.name + '}',
			get: function (val) {
				return PSAFS.i18n.text.common.title.DEALER + "-" + val;
			}
		},

		usedCarDealerTypeBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.viewUsedCarDealerTypeNamePermissionLevel.name
		),

		gMapTitle: {
			bind: '{dealerRecord}',
			/**
			 * @param {PSAFS.dealer.DealerDetailOTO}val
			 */
			get: function (val) {
				if (Ext.isObject(val)) {
					var geoCodeAddr = Ext.String.format('{0} {1}, {2}', val.street);
					return Ext.String.format('{0} ({1})', val.dealerName, geoCodeAddr);
				}
			}
		},

		germanyFlagHidden: {
			bind: '{dealerRecord.marketCode}',
			get: function (val) {
				if(val === "GERMANY") {
					return false;
				} else {
					return true;
				}
			}
		},

		italyFlagHidden: {
			bind: '{dealerRecord.marketCode}',
			get: function (val) {
				if(val === "ITALY") {
					return false;
				} else {
					return true;
				}
			}
		},

		franceFlagHidden: {
			bind: '{dealerRecord.marketCode}',
			get: function (val) {
				if(val === "FRANCE") {
					return false;
				} else {
					return true;
				}
			}
		},

		englishFlagHidden: {
			bind: '{dealerRecord.marketCode}',
			get: function (val) {
				if(val === "ENGLISH") {
					return false;
				} else {
					return true;
				}
			}
		},

		citroenLogoHidden: {
			bind: '{dealerRecord.mandantCode}',
			get: function (val) {
				if(val === PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.itemCode) {
					return false;
				} else {
					return true;
				}
			}
		},

		dsLogoHidden: {
			bind: '{dealerRecord.mandantCode}',
			get: function (val) {
				if(val === PSAFS.EnumMetadata.system.Mandant.constants.DS.itemCode) {
					return false;
				} else {
					return true;
				}
			}
		},

		opelLogoHidden: {
			bind: '{dealerRecord.mandantCode}',
			get: function (val) {
				if(val === PSAFS.EnumMetadata.system.Mandant.constants.OPEL.itemCode) {
					return false;
				} else {
					return true;
				}
			}
		},

		puegeotLogoHidden: {
			bind: '{dealerRecord.mandantCode}',
			get: function (val) {
				if(val === PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.itemCode) {
					return false;
				} else {
					return true;
				}
			}
		},

		vauxhallLogoHidden: {
			bind: '{dealerRecord.mandantCode}',
			get: function (val) {
				if(val === PSAFS.EnumMetadata.system.Mandant.constants.VAUXHALL.itemCode) {
					return false;
				} else {
					return true;
				}
			}
		}
	},

	data: {
		marketId: null,
		dealerId: null,
		dealerNumber: null,
		dealerRecord: null
	}
});