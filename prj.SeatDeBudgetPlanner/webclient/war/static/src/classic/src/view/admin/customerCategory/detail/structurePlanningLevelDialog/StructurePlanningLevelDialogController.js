/**
 * Structure Planning Level Dialog Controller
 *
 * @author bretislav.kindl
 * @since 24.10.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.structurePlanningLevelDialog.StructurePlanningLevelDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdbpStructurePlanningLevelDialogController',

	requires: [
		'BC.utils.RequestUtils',
	],

	onCloseDialog: function () {
		this.getViewModel().getStore('structurePlanningTreeStore').removeAll();
		this.getView().destroy();
	},

	onSave: function () {
		const me = this,
			v = me.getView();

		if (!v.getForm().isValid()) {
			return;
		}

		const saveData = this.createSaveData(),
			params = BC.utils.RequestUtils.encodeRequestParams(saveData);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/customerCategory/modifyCustomerCategoryStructurePlanningLevels.json',
				params: params,
			})
			.then(function (result) {
				if (result.success) {
					me.onCloseDialog();
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	createSaveData: function () {
		const me = this,
			vm = me.getViewModel();
		let customerCategoryIdList = [];
		let checkedRecords = vm.getStore('structurePlanningTreeStore').getData().items.filter((item) => {
			return item.getData().checked;
		});
		checkedRecords.forEach((record) => {
			customerCategoryIdList.push(record.getId());
		});
		return {
			customerCategoryStructureId: vm.get('customerCategoryStructureId'),
			dataSourceType: vm.get('dataSourceType'),
			customerCategoryIdList: customerCategoryIdList
		};
	},

	onDataSourceTypeChange: function (cmp, newValue) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		if (cmp.hasFocus) {
			const store = vm.getStore('structurePlanningTreeStore');
			v.setLoading(true);
			vm.set('dataSourceType', newValue);
			store.reload({
				params: {
					customerCategoryStructureId: vm.get('customerCategoryStructureId'),
					dataSourceType: newValue
				},
				callback: function (records, operation, success) {
					const listLoopFunc = function (list, level) {
						list.forEach((item) => {
							item.set('itemLevel', level);
							if (!item.leaf) {
								listLoopFunc(item.childNodes, level + 1);
							}
						});
					};
					listLoopFunc(records, 0);
					v.setLoading(false);
				}
			});
		}
	},

	onCheckChange: function (node, checked, e, eOpts) {
		this.checkchange(node, checked, e, {
			propagateUp: true,
			propagateDown: true
		});
		this.toggleTreeLevelColors();
	},

	/**
	 * Removes checked from all parents and children
	 * @param node
	 * @param checked
	 * @param e
	 * @param eOpts
	 */
	checkchange: function (node, checked, e, eOpts) {
		var me = this,
			parentNode, childNodes, len, i;

		childNodes = node.childNodes;
		len = childNodes.length;
		node.removeCls('showLevelColor');
		if (!(eOpts.propagateDown && eOpts.propagateUp)) {
			node.set('checked', checked);
		}
		if (childNodes && eOpts && eOpts.propagateDown) {
			for (i = 0; i < len; i++) {

				me.checkchange(childNodes[i], false, e, {
					propagateDown: true
				});
			}
		}
		//parent node uncheck
		if ((parentNode = node.parentNode)) {
			if (eOpts && eOpts.propagateUp) {
				me.checkchange(parentNode, false, e, {
					propagateUp: true
				});
			}
		}
	},

	/**
	 * Adds 'showLevelColor' cls to records for all parents of checked items
	 */
	toggleTreeLevelColors: function () {
		const me = this,
			v = me.getView(),
			structurePlanningLevelGrid = v.lookupReference('structurePlanningLevelGrid');

		structurePlanningLevelGrid.getChecked().forEach((node) => {
			me.toggleTreeLevel(node);
		});
	},

	toggleTreeLevel: function (node) {
		node.addCls('showLevelColor');
		if (node.parentNode) {
			this.toggleTreeLevel(node.parentNode);
		}
	},

	columnRenderer: function (value, metadata, record) {
		// if (record.get('checked')) {
		// 	metadata.tdCls += ' checked';
		// } else
			if (record.get('cls') === 'showLevelColor') {
			metadata.tdCls += ' item-level-' + record.getData().itemLevel;
		}
		return value;
	},

	/**
	 * @param {Ext.data.TreeStore} store
	 * @param {Ext.data.TreeModel[]} records
	 * @param {Boolean} successful
	 * @param {Ext.data.operation.Operation} operation
	 * @param {Ext.data.NodeInterface} node
	 */
	onStoreLoad: function (store, records, successful, operation, node, eOpts) {
		const listLoopFunc = function (list, level) {
			list.forEach((item) => {
				item.set('itemLevel', level);
				if (!item.leaf) {
					listLoopFunc(item.childNodes, level + 1);
				}
			});
		};
		listLoopFunc(records, 0);//adds itemLevel data to all records
		this.toggleTreeLevelColors();
	}
});