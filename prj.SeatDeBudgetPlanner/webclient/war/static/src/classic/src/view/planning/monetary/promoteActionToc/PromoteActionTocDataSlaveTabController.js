/**
 * Promote Action Toc Data Slave Tab Controller
 *
 * @author bretislav.kindl
 * @since 20.09.2022
 */
Ext.define('SDBP.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionTocDataSlaveTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel',
		'SDBP.modelGen.planning.monetary.action.toc.ChangedPromoteActionTocDataITOModel',
		'SDBP.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);
		let params = {
			promoteActionVersionId: vm.get('promoteActionVersionId')
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'textBlock/readPromoteActionTocData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.planning.monetary.action.toc.PromoteActionTocDataOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('promoteActionTocData', data);
					vm.getStore('gridStore').loadRawData(data.tocTextBlockList);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('tabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCancel: function () {
		this.getViewModel().set('tabMode', BC.utils.BehaviorUtils.modes.view);
		this.onRefresh();
	},

	onBtnAddNewRow: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let excludedTocTextBlockIdList = BC.utils.RecordUtils.idsOf(vm.getStore('gridStore').getData().items);
		let dlg = v.add({
			xtype: 'sdbpPromoteActionTocBrowseGridDialog',
			viewModel: {
				data: {
					promoteActionVersionId: vm.get('promoteActionVersionId'),
					excludedTocTextBlockIdList: excludedTocTextBlockIdList
				}
			}
		});
		dlg.on('newTocItemList', me.addNewTocItemRecords, me);
		dlg.show();
	},

	addNewTocItemRecords: function (newRecords) {
		const me = this,
			vm = me.getViewModel();

		vm.getStore('gridStore').loadRawData(newRecords, true);
	},

	onDeleteRecord: function () {
		const me = this,
			vm = me.getViewModel();

		vm.getStore('gridStore').remove(vm.get('selectedRecord'));
		vm.set('selectedRecord', null);
	},

	onUp: function () {
		const vm = this.getViewModel(),
			r = vm.get('selectedRecord'),
			s = vm.get('gridStore'),
			selectedIndex = s.indexOf(r);

		if (selectedIndex === 0) {
			return;
		}

		s.remove(r);
		let newRecord = s.insert(selectedIndex - 1, r)[0];
		vm.set('selectedRecord', newRecord);
	},

	onDown: function () {
		const vm = this.getViewModel(),
			r = vm.get('selectedRecord'),
			s = vm.get('gridStore'),
			selectedIndex = s.indexOf(r),
			numOfRecords = s.getData().items.length;

		if (selectedIndex >= numOfRecords - 1) {
			return;
		}

		s.remove(r);
		let newRecord = s.insert(selectedIndex + 1, r)[0];
		vm.set('selectedRecord', newRecord);
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (!v.down('form').isValid()) {
			return;
		}

		v.setLoading(true);
		let params = BC.utils.RecordUtils.getByTOMetadata(vm.get('promoteActionTocData'), SDBP.modelGen.planning.monetary.action.toc.ChangedPromoteActionTocDataITOModel.metadata);
		params.tocTextBlockIdList = BC.utils.RecordUtils.idsOf(vm.getStore('gridStore').getData().items);

		BC.utils.RequestUtils
			.ajax({
				url: 'textBlock/modifyPromoteActionTocData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					if (v.hasListener('datachanged')) {
						var dataChangedArgs = {
							idName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionId.name,
							idValue: vm.get('promoteActionId'),
							recordState: BC.utils.RecordUtils.recordState.UPDATED
						};
						v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
						// refresh is called by refresh management plugin in PromoteActionDetailTab - slaveTabPanel
					}
					else {
						me.onRefresh();
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	generateCustomerTocDocument: function (component, e) {
		this.generateTocDocument(SDBP.EnumMetadata.planning.monetary.PromoteActionSectionDocumentType.constants.CUSTOMER.name);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	generateInternalTocDocument: function (component, e) {
		this.generateTocDocument(SDBP.EnumMetadata.planning.monetary.PromoteActionSectionDocumentType.constants.INTERNAL.name);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	generateHandelTocDocument: function (component, e) {
		this.generateTocDocument(SDBP.EnumMetadata.planning.monetary.PromoteActionSectionDocumentType.constants.DEALER.name);
	},

	generateTocDocument: function (documentType) {
		var vm = this.getViewModel(),
			promoteActionVersionId = vm.get('promoteActionVersionId');

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'textBlock/readPromoteActionTocDocument.json',
					params: {
						promoteActionVersionId: promoteActionVersionId,
						documentType: documentType
					}
				}
			},
			true
		);
	}
});