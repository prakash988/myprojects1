/**
 * SalesRegistrationDialogViewModel
 *
 * @author petr.darbujan
 * @since 18.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SalesRegistrationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSalesRegistrationDialogViewModel',

	requires: [
		'BC.data.GridStore',
		'Ext.data.proxy.Memory',
		'SDSC.i18n',
		'SDSC.modelGen.sales.AvailableSaleItemTOModel',
		'SDSC.modelGen.sales.SaleRegistrationCreationDataOTOModel',
		'SDSC.store.InfiniteStore'
	],

	stores: {
		salesmanSaleListStore: {
			type: 'InfiniteStore',
			model: 'SDSC.modelGen.sales.AvailableSaleItemTOModel',
			proxy: {
				type: 'memory'
			}
		},
		dealerSaleListStore: {
			type: 'InfiniteStore',
			model: 'SDSC.modelGen.sales.AvailableSaleItemTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		salesmanNadinRadioLabel: {
			bind: '{salesmanNumber}',
			get: function (salesmanNumber) {
				return Ext.String.format(SDSC.i18n.text.VERKAUF_EINES_FAHRZEUGS_MELDEN__DAS_IN_NADIN_MIT_MEINER_VERKAUFER_NR___0__BESTELLT_WORDEN_IST_, salesmanNumber);
			}
		},
		dealerNadinRadioLabel: {
			bind: '{dealerNumber}',
			get: function (dealerNumber) {
				return Ext.String.format(SDSC.i18n.text.ABVERKAUF_EINES_VORFUHRWAGENS_MELDEN_DER_IN_NADIN_MIT_DER_HANDLERNUMMERBZW__HANDLERGRUPPE__0__HINTERLEGT_IST_, dealerNumber);
			}
		},
		manualSelectionHidden: {
			bind: '{saleRegistrationType}',
			get: function (saleRegistrationType) {
				return saleRegistrationType !== SDSC.EnumMetadata.sale.SaleRegistrationType.constants.MANUAL.name;
			}
		},
		activeSaleListStore: {
			bind: '{saleRegistrationType}',
			get: function (saleRegistrationType) {
				let activeStore;
				if (saleRegistrationType === SDSC.EnumMetadata.sale.SaleRegistrationType.constants.NADIN_SALESMAN_CAR.name) {
					activeStore = this.get('salesmanSaleListStore');
				} else {
					activeStore = this.get('dealerSaleListStore');
				}
				return activeStore;
			}
		}
	},

	data: {
		salesmanNumber: '',
		dealerNumber: '',
		salesmanId: null,
		selectedSaleItem: null,
		saleRegistrationData: null,
		saleRegistrationType: SDSC.EnumMetadata.sale.SaleRegistrationType.constants.NADIN_SALESMAN_CAR.name
	}
});
