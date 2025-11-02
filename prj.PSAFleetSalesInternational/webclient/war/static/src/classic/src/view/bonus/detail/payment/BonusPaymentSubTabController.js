/**
 * Bonus Detail Payment Sub Tab Controller
 *
 * @author jakub.moravec
 * @since 24-09-2020
 */
Ext.define('PSAFS.view.bonus.detail.payment.BonusPaymentSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsBonusPaymentSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.bonus.payment.ChangedBonusPaymentDataITOModel',
		'PSAFS.view.bonus.detail.BonusMessageUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);
		let params = { bonusId: vm.get('bonusId') };

		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/readBonusPaymentDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.bonus.payment.BonusPaymentDataOTO} */
				const data = result.data;

				if (result.success === true && data) {
					Ext.suspendLayouts();

					if (vm.get('activateEditModeOnFirstRefresh')){
						vm.set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
						vm.set('activateEditModeOnFirstRefresh', false);
					}

					vm.set('bonusPaymentSubTabData', data);
					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},


	onEdit: function () {
		this.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		const me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			});
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			form = v.down('bcFormPanel'),
			bonusPaymentSubTabData = vm.get('bonusPaymentSubTabData'),
			url = 'bonus/updatePaymentData.json';

		if (!form.isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		v.setLoading(true);

		/** @type{PSAFS.bonus.payment.ChangedBonusPaymentDataITO} */
		let params = BC.utils.RecordUtils.getByTOMetadata(bonusPaymentSubTabData, PSAFS.modelGen.bonus.payment.ChangedBonusPaymentDataITOModel.metadata);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					const data = result.data;
					PSAFS.view.bonus.detail.BonusMessageUtils.showInvalidatedProfitabilityStudyDialog(data.invalidatedProfitabilityStudyList);
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					v.fireEvent('datachanged', v);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	}
});
