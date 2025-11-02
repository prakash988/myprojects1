/**
 *
 * @author adam.dressler
 * @since 18.01.2019
 */
Ext.define('SDSC.community.widgets.member.tocUserAgreement.TocUserAgreementWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscTocUserAgreementWidgetController',

	requires: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.participation.SalesmanRegistrationITOModel',
		'SDSC.modelGen.participation.TocUserAgreementITOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'participation/readTocUserAgreement.json'
			})
			.then(function (result) {
				var data = result.data;
				if (result.success && data) {
					// data.salesmanRegistrationPermissionLevel = 'ENABLED';
					vm.set('userAgreement', data);
					vm.getStore('salesmanTypeStore').loadData(data.availableSalesmanTypeList);
					vm.notify();
				} else {
					// view.setLoading(false);
				}
			})
			// .always(view.setLoading.bind(view, false))d
			.done();
	},

	onEmailEdit: function () {
		this.getViewModel().set('emailEditing', true);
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
		this.getViewModel().set('emailEditing', false);
	},

	onAcceptTermOfConditions: function () {
		// acceptTermOfConditions
		var me = this,
			userAgreement = this.getViewModel().get('userAgreement'),
			params = BC.utils.RecordUtils.getByTOMetadata(userAgreement, SDSC.modelGen.participation.TocUserAgreementITOModel.metadata);

		BC.utils.RequestUtils
			.ajax({
				url: 'participation/acceptTermOfConditions.json',
				params: params
			})
			.then(function (result) {
				if (result.success) {
					location.reload();
				} else {
					// view.setLoading(false);
				}
			})
			// .always(view.setLoading.bind(view, false))
			.done();
	},

	onRegisterSalesman: function(){
		var me = this,
			userAgreement = this.getViewModel().get('userAgreement'),
			params = BC.utils.RecordUtils.getByTOMetadata(userAgreement, SDSC.modelGen.participation.SalesmanRegistrationITOModel.metadata);

		BC.utils.RequestUtils
			.ajax({
				url: 'participation/registerSalesman.json',
				params: params
			})
			.then(function (result) {
				if (result.success) {
					location.reload();
				} else {
					// view.setLoading(false);
				}
			})
			// .always(view.setLoading.bind(view, false))
			.done();
	},

	onRejectAgreement: function () {
		SDSC.community.widgets.member.RejectAgreementDialog.show();
	}
});