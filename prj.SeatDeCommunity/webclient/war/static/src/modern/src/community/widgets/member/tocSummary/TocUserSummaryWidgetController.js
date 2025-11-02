/**
 *
 * @author adam.dressler
 * @since 18.01.2019
 */
Ext.define('SDSC.community.widgets.member.tocSummary.TocUserSummaryWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscTocUserSummaryWidgetController',

	requires: [
		'BC.utils.RequestUtils',
		'SDSC.i18n'
	],

	onRefresh: function () {
		var vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'participation/readTocUserSummary.json'
			})
			.then(function (result) {
				var data = result.data;
				if (result.success && data) {
					vm.set('userSummary', data);
					var acceptBoxLabel = Ext.String.format(
						SDSC.i18n.text.ICH_AKZEPTIERE_DIE_AKTIONSBEDINGUNGEN_DIESES_VERKAUFSWETTBEWERBS_UND_ERKLARE_HIERMIT_MEINE_TEILNAHME__TEILNAHME_WURDE_ERKLART_AM__0___,
						data.tocAcceptanceDate.split(' ')[0]
					);

					vm.set('acceptBoxLabel', acceptBoxLabel);
				} else {
					// view.setLoading(false);
				}
			})
			// .always(view.setLoading.bind(view, false))d
			.done();
	},

	onEmailEdit: function () {
		var vm = this.getViewModel();
		vm.set('originalSaleCompetitionEmail', vm.get('userSummary.saleCompetitionEmail'));
		vm.set('emailEditing', true);
	},

	onEmailSave: function () {
		var me = this,
			vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'participation/modifySalesCompetitionEmail.json',
				params: {
					email: vm.get('userSummary.saleCompetitionEmail'),
					changeTimeStamp: vm.get('userSummary.changeTimestamp')
				}
			})
			.then(function (result) {
				if (result.success) {
					vm.set('emailEditing', false);
					me.onRefresh();
				} else {
					// view.setLoading(false);
				}
			})
			// .always(view.setLoading.bind(view, false))
			.done();
	},

	onEmailEditCancel: function () {
		var vm = this.getViewModel();
		vm.set('userSummary.saleCompetitionEmail', vm.get('originalSaleCompetitionEmail'));
		vm.set('emailEditing', false);
	},

	onRejectAgreement: function () {
		SDSC.community.widgets.member.RejectAgreementDialog.show();
	}
});
