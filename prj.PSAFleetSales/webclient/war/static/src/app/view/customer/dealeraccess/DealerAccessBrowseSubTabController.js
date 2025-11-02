/**
 * Dealer access SubTab controller
 *
 * @author adam.dressler
 * @since 08.02.2018
 */
Ext.define('PSAFS.view.customer.dealeraccess.DealerAccessBrowseSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsDealerAccessBrowseSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.ChangedCustomerDealerAccessDataITOModel',
		'PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel'
	],

	onRefresh: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerId: vm.get('customerId'),
				mandantContext: vm.get('mandantContext')
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerDealerAccessData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/** @type{PSAFS.customer.CustomerDealerAccessDataOTO} data */
				var data = result.data;

				if (result.success && data) {
					vm.getStore('dealerAccessStore').setData(data.dealerList);
					vm.set('dealerAccessSubTabRecord', data);

					vm.set(PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel.metadata.customerSubsidiaryDataModificationPermissionLevel.name,
						data.customerDealerAccessDataModificationPermissionLevel);

					vm.notify();
					view.refreshMode();
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onNewDealer: function () {
		this.getViewModel().set('dealerAccessDetailRecord', null);
		this.getView().getDealerAccessDialog().show();
	},

	onRemoveDealer: function () {
		var vm = this.getViewModel(),
			record = vm.get('dealerAccessGridSelection'),
			store = vm.getStore('dealerAccessStore');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
			if (choice === 'yes') {
				store.remove(record);
				record.destroy();
				vm.set('dealerAccessGridSelection', null);
			}
		}, {
			mandantContext: vm.get('mandantContext')
		});
	},

	onDialogOk: function () {
		var view = this.getView(),
			vm = this.getViewModel(),
			dealerAccessStore = vm.getStore('dealerAccessStore'),
			params = {
				dealerId: vm.get('dealerAccessDetailRecord.dealerName.id'),
				mandantContext: vm.get('mandantContext')
			};

		view.getDealerAccessDialog().hide();
		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/readDealerInfo.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					if (dealerAccessStore.findExact('dealerId', result.data.dealerId) === -1) {
						dealerAccessStore.add(result.data);
					}
				}
			}).always(view.setLoading.bind(view, false))
			.done()
	},

	onCancel: function () {
		var me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getView().getDealerAccessDialog().hide();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	onEdit: function () {
		this.getViewModel().set('dealerAccessSubTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	ACCESSIBLE_FOR_PARTICULAR_DEALERS: PSAFS.EnumMetadata.customer.CustomerDealerAccessType.constants.ACCESSIBLE_FOR_PARTICULAR_DEALERS.name,

	/**
	 * @returns {PSAFS.customer.ChangedCustomerDealerAccessDataITO}
	 */
	createChangedCustomerSubsidiaryDataITO: function () {
		var vm = this.getViewModel(),
			formData = this.getViewModel().get('dealerAccessSubTabRecord'),
			dealerAccessStore = vm.getStore('dealerAccessStore'),
			/** @type PSAFS.customer.ChangedCustomerDealerAccessDataITO */
			ito  = BC.utils.RecordUtils.getByTOMetadata(formData, PSAFS.modelGen.customer.ChangedCustomerDealerAccessDataITOModel.metadata);

		ito.dealerList = [];

		dealerAccessStore.each(function (item) {
			ito.dealerList.push(item.get('dealerId'))
		});

		ito['mandantContext'] = vm.get('mandantContext');

		return ito;
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = this.createChangedCustomerSubsidiaryDataITO(),
			doSave = function () {

			v.setLoading();
				BC.utils.RequestUtils
					.ajax({
						url: 'customer/updateCustomerDealerAccessData.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext'),
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {
							v.fireEvent('dataChanged');
							me.getViewModel().set('dealerAccessSubTabMode', BC.utils.BehaviorUtils.modes.view);
							me.onRefresh();
						}
					}).always(v.setLoading.bind(v, false))
					.done()
			};

		if (!params.dealerList.length && params.customerDealerAccessType === this.ACCESSIBLE_FOR_PARTICULAR_DEALERS) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.customer.dealeraccess.alert.LISTEMPTY, vm.get('mandantContext'));
			return
		}

		if (params.dealerList.length && params.customerDealerAccessType !== this.ACCESSIBLE_FOR_PARTICULAR_DEALERS) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.dealeraccess.confirm.LISTWILLBECLEARED,
				function (choice) {
					if (choice === 'yes') {
						params.dealerList = [];
						doSave();
					}
				}, {
					mandantContext: vm.get('mandantContext')
				});
			return
		}

		doSave();
	},

	onEditCancel: function () {
		var me = this,
			vm = this.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('dealerAccessSubTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}, {
				mandantContext: vm.get('mandantContext')
			});
	}
});