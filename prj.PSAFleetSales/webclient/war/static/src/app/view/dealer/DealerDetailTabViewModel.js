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

		linkedDealerIconClass: {
			bind: '{otherMandantDealerLink}',
			/**
			 * @type {PSAFS.common.OtherMandantDataLinkOTO} otherMandantCustomerLink
			 */
			get: function (otherMandantDealerLink) {
				return Ext.isObject(otherMandantDealerLink) ? otherMandantDealerLink.userContextCode === 'P' ? 'peugeot-icon' : 'citroen-icon': null
			}
		},

		isLinkedMandantDealerHidden: {
			bind: '{otherMandantDealerLink}',
			/**
			 * @type {PSAFS.common.OtherMandantDataLinkOTO} otherMandantCustomerLink
			 */
			get: function (otherMandantDealerLink) {
				return Ext.isObject(otherMandantDealerLink) ? otherMandantDealerLink.dataLinkPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name : true
			}
		},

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
		}
	},

	data: {
		dealerId: null,
		dealerNumber: null,
		dealerRecord: null,
		otherMandantDealerLink: null
	}
});