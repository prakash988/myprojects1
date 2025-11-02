/**
 *SlotMachine Prize Category Browse SubTab Controller
 *
 * @author Divya Sharma
 * @since 13-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryBrowseSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePrizeCategoryBrowseSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBrowseViewOTOModel'
	],

	onRender: function () {
		this.getView().setLoading();
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var store,
			v = this.getView(),
			isPrizeCategoryTabHidden = this.getViewModel().get('isPrizeCategoryTabHidden'),
			prizeCategoryDetail = v.lookupReference('prizeCategoryDetail');

		if (isPrizeCategoryTabHidden) {
			v.remove(prizeCategoryDetail, true);
			store = this.getViewModel().getStore('slotMachinePrizeCategoryGridStore');
			if (!store) {
				this.getViewModel().notify();
				store = this.getViewModel().getStore('slotMachinePrizeCategoryGridStore');
			}
			if (store) {
				store.reload();
			}
		}
		else {
			prizeCategoryDetail.getController().onRefresh();
		}

		v.setLoading(false);
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {SDSC.lottery.slotmachine.config.SlotMachinePrizeCategoryBrowseViewOTO} */
			d = data.data;

		vm.set(
			SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBrowseViewOTOModel.metadata.slotMachinePrizeCategoryCreationPermissionLevel.name,
			d.slotMachinePrizeCategoryCreationPermissionLevel
		);
	},

	onNewCategoryButtonClick: function () {
		var vm = this.getViewModel();
		vm.set('isPrizeCategoryTabHidden', false);
		this.doOpenDetail(BC.utils.BehaviorUtils.modes.create, null);
	},

	onPrizeCategoryDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			slotMachinePrizeCategoryId = vm.get('selectedPrizeCategoryRecord.slotMachinePrizeCategoryId');

		if (Ext.isEmpty(slotMachinePrizeCategoryId)) {
			return
		}
		vm.set('prizeCategoryBaseDataMode', BC.utils.BehaviorUtils.modes.view);
		vm.set('isPrizeCategoryTabHidden', false);
		this.doOpenDetail(BC.utils.BehaviorUtils.modes.view, slotMachinePrizeCategoryId);
	},

	/**
	 * Opens prizeCategory-detail
	 * @param {String} prizeCategoryDetailMode {@link BC.utils.BehaviorUtils.modes}
	 * @param {Number/null} slotMachinePrizeCategoryId (null for "create" mode only
	 */
	doOpenDetail: function (prizeCategoryDetailMode, slotMachinePrizeCategoryId) {
		var me = this,
			v = me.getView();

		v.add(Ext.apply({
			viewModel: {
				data: {
					slotMachinePrizeCategoryId: slotMachinePrizeCategoryId,
					prizeCategoryDetailMode: prizeCategoryDetailMode
				}
			}, listeners: {
				datachanged: function () {
					me.onRefresh.call(me);
				}
			}
		}, me.getView().getPrizeCategoryDetailConfig()));
	}
});