/**
 * DealerContactPersonDetailDialogController
 *
 * @author Sreeraj Rajappan
 * @since 13-02-2018
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactPersonDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsDealerContactPersonDetailDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'PSAFS.i18n'
	],

	loadDetail: function (dealerPersonId, mode) {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView(),
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.edit.LABEL : BC.i18n.text.common.btn.details.LABEL,
			params = {};

		vm.set('dealerPersonId', dealerPersonId);

		params.dealerPersonId = dealerPersonId;
		params.mandantContext = vm.get('mandantContext');

		dlg.setTitle(PSAFS.i18n.text.common.title.CONTACTPERSON + " - " + modeLabel);
		dlg.show();
		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/readDealerPersonDetail.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.dealer.DealerPersonDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {

					vm.set('dealerContactPersonDialogData', data);

					if (data.dealerPersonModificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.DISABLED.name) {
						vm.set('dealerContactPersonDialogMode', BC.utils.BehaviorUtils.modes.view);
					}
					else {
						vm.set('dealerContactPersonDialogMode', mode);
					}
					vm.notify();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onEdit: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView();

		vm.set('dealerContactPersonDialogMode', BC.utils.BehaviorUtils.modes.edit);
		dlg.setTitle(PSAFS.i18n.text.common.title.CONTACTPERSON + " - " + BC.i18n.text.common.btn.edit.LABEL);
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			changedData = me.createChangedDealerPersonITO(),
			params = BC.utils.RequestUtils.encodeRequestParams(changedData),
			dealerPersonId = vm.get('dealerPersonId'),
			callback;

		v.setLoading(true);

		callback = function () {
			me.loadDetail(dealerPersonId, BC.utils.BehaviorUtils.modes.view);
			vm.getParent().getView().getController().onRefresh();
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/updateDealerPerson.json',
				tContext: vm.get('tContext'),
				params: params,
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {

				if (result.success) {

					callback(result.data);

					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	createChangedDealerPersonITO: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.dealer.DealerPersonDetailOTO}
			 */
			dialogData = vm.get('dealerContactPersonDialogData'),
			/**
			 * @type {PSAFS.dealer.ChangedDealerPersonITO}
			 */
			params = {};

		params.dealerPersonId = dialogData.dealerPersonId;
		params.mobile = dialogData.mobile;
		params.phone = dialogData.phone;
		params.email = dialogData.email;
		params.changeTimestamp = dialogData.changeTimestamp;
		params.jobId = Ext.isObject(dialogData.job) ? dialogData.job.id : dialogData.job;
		params.salutationId = Ext.isObject(dialogData.salutation) ? dialogData.salutation.id : dialogData.salutation;

		params['mandantContext'] = vm.get('mandantContext');

		return params;
	},

	onCancel: function () {
		var me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.loadDetail(vm.get('dealerPersonId'), BC.utils.BehaviorUtils.modes.view);
				}
			}, {
				mandantContext: vm.get('mandantContext')
			}
		);
	},

	onCloseDialog: function () {
		this.getView().hide();
	}
});