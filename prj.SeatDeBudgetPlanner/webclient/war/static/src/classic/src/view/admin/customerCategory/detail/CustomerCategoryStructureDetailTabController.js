/**
 * Customer Category Structure Detail Tab Controller
 *
 * @author bretislav.kindl
 * @since 14.08.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCustomerCategoryStructureDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'Ext.grid.column.Column',
		'Ext.tree.Column',
		'SDBP.i18n',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel',
		'SDBP.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog',
		'SDBP.view.admin.customerCategory.detail.structurePlanningLevelDialog.StructurePlanningLevelDialog'
	],

	uses: [
		'BC.utils.MessageUtils',
		'BC.utils.StringUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			tabMode = vm.get('tabMode');

		v.setLoading(true);
		let params = {};

		if (tabMode === BC.utils.BehaviorUtils.modes.view) {
			params.customerCategoryStructureId = vm.get('customerCategoryStructureId');
		} else if (!Ext.isEmpty(vm.get('sourceCustomerCategoryStructureId'))) {
			params.sourceCustomerCategoryStructureId = vm.get('sourceCustomerCategoryStructureId');
		}

		BC.utils.RequestUtils
			.ajax({
				url: tabMode === BC.utils.BehaviorUtils.modes.create
					? 'admin/customerCategory/readCustomerCategoryStructureDetailForNew.json'
					: 'admin/customerCategory/readCustomerCategoryStructureDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type { SDBP.admin.customer.CustomerCategoryStructureDetailOTO} */
				const data = result.data;

				if (result.success) {
					vm.set('transactionId', data.transactionId);
					vm.set('detailData', data);
					let columns = me.resolveTreePanelColumns(data.customerCategoryKpiDescriptionList, data.customerCategoryStructureMemberList, data.processingTypeDescriptionList);
					v.lookupReference('treeGrid').reconfigure(null, columns);
					let customerCategoryStructureMemberList = data.customerCategoryStructureMemberList;
					me.processCustomerCategoryStructureMemberList(customerCategoryStructureMemberList);
					vm.getStore('treeStore').setRoot({
						children: customerCategoryStructureMemberList,
						expanded: true
					});

					me.setDragDropMode(tabMode);
					if (data.transactionId) {
						vm.set('transactionId', data.transactionId);
					}

				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {SDBP.admin.customer.CustomerCategoryStructureMemberItemOTO[]} customerCategoryStructureMemberList
	 * @return {*}
	 */
	processCustomerCategoryStructureMemberList: function (customerCategoryStructureMemberList) {

		const listLoopFunc = function (list, level) {
			list.forEach((item) => {
				item.itemLevel = level;
				if (item.leaf) {
					let keys = Object.keys(item.customerClusterValueMap);
					keys.forEach((key) => {
						item[key] = true;
					});
					keys = Object.keys(item.customerCategoryKpiValueMap);
					keys.forEach((key) => {
						item[key] = true;
					});
				} else {
					listLoopFunc(item.children, level + 1);
				}
			});
		};
		listLoopFunc(customerCategoryStructureMemberList, 1);

		return customerCategoryStructureMemberList;
	},

	getCol: function (config) {
		let defaultColumnWidth = 100;
		config.sortable = false;
		config.style = 'text-align: center;';
		config.width = config.width || defaultColumnWidth;
		config.cellTooltip = true;

		return BC.utils.ClassicGridUtils.getColumnByType(config);
	},

	/**
	 *
	 * @param {SDBP.admin.customer.CustomerCategoryKpiDescriptionOTO[]} customerCategoryKpiDescriptionList
	 * @param {SDBP.admin.customer.CustomerCategoryStructureMemberItemOTO[]} customerCategoryStructureMemberList
	 * @param {SDBP.admin.customer.ProcessingTypeDescriptionOTO[]} processingTypeDescriptionList
	 * @return {[{renderer: string, xtype: string, dataIndex: string, width: number, style: string, sortable: boolean, locked: boolean, cellTooltip: boolean}]}
	 */
	resolveTreePanelColumns: function (customerCategoryKpiDescriptionList, customerCategoryStructureMemberList, processingTypeDescriptionList) {
		var customerCategoryStructureMemberItemOTO = SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel.metadata,
			columns = [{
				xtype: 'treecolumn',
				sortable: false,
				locked: true,
				width: 230,
				dataIndex: customerCategoryStructureMemberItemOTO.customerCategoryName.name,
				cellTooltip: true,
				renderer: 'columnRenderer'
			}];

		columns.push(
			this.getCol({
				text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.text.CUSTOMERCATEGORYNAME,
				tooltip: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.tooltip.CUSTOMERCATEGORYNAME,
				metadata: customerCategoryStructureMemberItemOTO.customerCategoryName,
				locked: true,
				renderer: 'columnRenderer'
			}),
			this.getCol({
				text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.text.CUSTOMERCATEGORYCODE,
				tooltip: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.tooltip.CUSTOMERCATEGORYCODE,
				metadata: customerCategoryStructureMemberItemOTO.customerCategoryCode,
				locked: true,
				renderer: 'columnRenderer'
			}),
			this.getCol({
				text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.INCENTIVETYPE,
				tooltip: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.incentiveType.TOOLTIP,
				metadata: customerCategoryStructureMemberItemOTO.incentiveType,
				renderer: 'columnRenderer'
			}),
			this.getCol({
				text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.DEMOCARCUSTOMERCATEGORY,
				tooltip: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.demoCarCustomerCategory.TOOLTIP,
				metadata: customerCategoryStructureMemberItemOTO.isDemoCarCustomerCategory,
				renderer: 'boolean2Renderer'
			}),
			this.getCol({
				text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.DESCRIPTION,
				tooltip: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.description.TOOLTIP,
				metadata: customerCategoryStructureMemberItemOTO.description,
				renderer: 'columnRenderer'
			}),
			this.getCol({
				text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.VALIDSINCE,
				tooltip: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.validSince.TOOLTIP,
				metadata: customerCategoryStructureMemberItemOTO.validSince,
				renderer: 'dateRenderer'
			}),
			this.getCol({
				text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.VALIDUNTIL,
				tooltip: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.column.validUntil.TOOLTIP,
				metadata: customerCategoryStructureMemberItemOTO.validUntil,
				renderer: 'dateRenderer'
			}),
		);

		let customerCategoryKpiDescriptionListColumn = {
			text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.text.CUSTOMERCATEGORYKPIDESCRIPTIONLIST,
			style: {
				'text-align': 'center'
			},
			columns: this.resolveCustomerCategoryKpiDescriptionList(customerCategoryKpiDescriptionList)
		};
		columns.push(customerCategoryKpiDescriptionListColumn);

		let processingTypeDescriptionListColumn = {
			text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.text.PROCESSINGTYPEDESCRIPTIONLIST,
			style: {
				'text-align': 'center'
			},
			columns: this.resolveProcessingTypeDescriptionList(processingTypeDescriptionList)
		};
		columns.push(processingTypeDescriptionListColumn);

		return columns;
	},

	/**
	 * @param {SDBP.admin.customer.ProcessingTypeDescriptionOTO[]} processingTypeDescriptionList
	 */
	resolveProcessingTypeDescriptionList: function (processingTypeDescriptionList) {
		let columns = [];

		processingTypeDescriptionList.forEach((processingTypeDescription) => {
			let customerClusterDescriptionListColumns = [];
			processingTypeDescription.customerClusterDescriptionList.forEach((customerClusterDescription) => {
				let newCustomerClusterDescriptionColumn = {
					xtype: 'gridcolumn',
					style: {
						'text-align': 'center'
					},
					text: customerClusterDescription.customerClusterName,
					tooltip: customerClusterDescription.customerClusterName,
					dataIndex: customerClusterDescription.customerClusterCode,
					renderer: 'cellRenderer'
				};
				customerClusterDescriptionListColumns.push(newCustomerClusterDescriptionColumn);
			});
			let newColumn = {
				text: processingTypeDescription.processingTypeName,
				style: {
					'text-align': 'center'
				},
				columns: customerClusterDescriptionListColumns,
				renderer: 'columnRenderer'
			};
			columns.push(newColumn);
		});

		return columns;
	},

	/**
	 * @param {SDBP.admin.customer.CustomerCategoryKpiDescriptionOTO[]} customerCategoryKpiDescriptionList
	 */
	resolveCustomerCategoryKpiDescriptionList: function (customerCategoryKpiDescriptionList) {
		let columns = [];

		customerCategoryKpiDescriptionList.forEach((customerCategoryKpiDescription) => {
			let newColumn = {
				xtype: 'gridcolumn',
				style: {
					'text-align': 'center'
				},
				text: customerCategoryKpiDescription.customerCategoryKpiName,
				tooltip: customerCategoryKpiDescription.customerCategoryKpiName,
				dataIndex: customerCategoryKpiDescription.customerCategoryKpiCode,
				renderer: 'cellRenderer'
			};
			columns.push(newColumn);
		});

		return columns;
	},

	booleanRenderer: function (value, metadata, record) {
		this.columnRenderer(value, metadata, record);
		metadata.style = 'text-align: center;';
		return (value === null)
			? ''
			: (value)
				? '<div data-qtip="Yes" class="fa fa-check green">&nbsp;</div>'
				: '<div data-qtip="No" class="fa fa-times red">&nbsp;</div>'
	},

	boolean2Renderer: function (value, metadata, record) {
		this.columnRenderer(value, metadata, record);
		metadata.style = 'text-align: center;';
		return (value === null)
			? ''
			: (value)
				? '<div data-qtip="Yes" class="fa fa-check green">&nbsp;</div>'
				: '<div data-qtip="No" class="fa fa-times red">&nbsp;</div>'
	},

	dateRenderer: function (value, metadata, record) {
		this.columnRenderer(value, metadata, record);
		if (record.raw.validSince && record.raw.validUntil) {
			return BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY)
		}
	},

	columnRenderer: function (value, metadata, record) {

		if (record.getData().itemLevel === 3) {
			metadata.tdCls = 'item-level-3-grey-c';
		} else if (record.getData().itemLevel === 2) {
			metadata.tdCls = 'item-level-2-grey-c';
		} else if (record.getData().itemLevel === 1) {
			metadata.tdCls = 'item-level-1-grey-c';
		} else if (record.getData().itemLevel === 0) {
			metadata.tdCls = 'item-level-0-grey-c';
		}
		return Ext.isObject(value)
			? value.text
			: value;
	},

	cellRenderer: function (value, metaData, record) {
		this.columnRenderer(value, metaData, record);

		if (value) {
			metaData.style = 'text-align: center;';
			return '<div class="fa fa-times">&nbsp;</div>'
		}
	},

	/**
	 * Disable/Enable drag&drop based on tabMode
	 * @param {String} tabMode
	 */
	setDragDropMode: function (tabMode) {
		const me = this,
			v = me.getView(),
			isGridLockingEnabled = v.down('sdbpTreeGrid').enableLocking;

		//To ensure plugin functionality for both 'enableLocking' TreeGrid configurations
		const dragDropPlugin = isGridLockingEnabled
			? v.down('sdbpTreeGrid').getView().lockedView.getPlugin('gridviewdragdrop-customer-category-structure')
			: v.down('sdbpTreeGrid').getView().getPlugin('gridviewdragdrop-customer-category-structure');

		if (dragDropPlugin) {
			tabMode === BC.utils.BehaviorUtils.modes.view
				? dragDropPlugin.dragZone.lock()
				: dragDropPlugin.dragZone.unlock();
		}
	},

	/**
	 *
	 * @param {Ext.data.TreeModel} parentNode of the customerCategory that has been just dropped
	 */
	orderCustomerCategoryStructureMembers: function (parentNode) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			customerCategoryIdList = [];

		parentNode.childNodes.forEach((record, i) => {

			customerCategoryIdList.push(record.getId());


		});

		v.setLoading(true);

		const params = {
			customerCategoryStructureId: vm.get('customerCategoryStructureId'),
			parentCustomerCategoryId: parentNode.getId(),
			customerCategoryIdList: customerCategoryIdList,
			transactionId: vm.get('transactionId'),
		};

		// if (tabMode === BC.utils.BehaviorUtils.modes.create) {
		// 	params.transactionId = vm.get('detailData.' + SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel.metadata.transactionId.name);
		// } else {
		// 	params.customerCategoryStructureId = vm.get('customerCategoryStructureId');
		// }

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/customerCategory/orderCustomerCategoryStructureMembers.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

				/** @type { SDBP.admin.customer.CustomerCategoryStructureMemberModificationResultOTO} */
				const data = result.data;

				if (result.success && data) {
					me.updateMemberList(data.customerCategoryStructureMemberList)
				} else {
					BC.utils.MessageUtils.showMsgBox(data.message);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},


	onEdit: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);
		let params = {
			customerCategoryStructureId: vm.get('customerCategoryStructureId')
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/customerCategory/startCustomerCategoryStructureTransaction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.common.StartTransactionResultOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
					me.setDragDropMode(BC.utils.BehaviorUtils.modes.edit);
					vm.set('transactionId', data.transactionId);

					if (data.reloadRequired) {
						me.onRefresh();
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEditCancel: function () {
		const me = this;
		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				const v = me.getView(),
					vm = me.getViewModel();

				if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.create) {
					me.onClose();
				} else {
					v.setLoading(true);
					let params = {
						customerCategoryStructureId: vm.get('customerCategoryStructureId'),
						transactionId: vm.get('transactionId')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'admin/customerCategory/rollbackCustomerCategoryStructureTransaction.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
							tContext: vm.get('tContext')
						})
						.then(function (result) {
							if (result.success) {
								vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
								me.onRefresh();
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			}
		});
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onSave: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			tabMode = vm.get('tabMode');

		// if (!v.getForm().isValid()) {
		// 	return;
		// }

		const paramData = me.processParamData(),

			/** @type {SDBP.admin.customer.ChangedCustomerCategoryStructureITO | SDBP.admin.customer.NewCustomerCategoryStructureITO} */
			params = BC.utils.RequestUtils.encodeRequestParams(paramData),

			url = tabMode === BC.utils.BehaviorUtils.modes.edit
				? 'admin/customerCategory/modifyCustomerCategoryStructure.json'
				: 'admin/customerCategory/createCustomerCategoryStructure.json';

		me.doSave(url, params);
	},

	/**
	 * @param {SDBP.admin.customer.ChangedCustomerCategoryStructureITO|SDBP.admin.customer.NewCustomerCategoryStructureITO} params
	 * @param {String} url
	 */
	doSave: function (url, params) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
			})
			.then(function (result) {
				if (result.success) {
					if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.create) {
						vm.set('customerCategoryStructureId', result.data.id);
					}
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}

					me.onRefresh();
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	processParamData: function () {
		const me = this,
			vm = me.getViewModel(),
			tabMode = vm.get('tabMode');

		const paramData = {
			customerStructureState: BC.utils.RecordUtils.idOf(vm.get('detailData.' + SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel.metadata.customerCategoryStructureState.name)),
			transactionId: vm.get('transactionId')
		};

		if (tabMode === BC.utils.BehaviorUtils.modes.create) {
			paramData.sourceCustomerCategoryStructureId = vm.get('sourceCustomerCategoryStructureId');
			paramData.transactionId = vm.get('detailData.' + SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel.metadata.transactionId.name);
		} else {
			paramData.changeTimestamp = vm.get('detailData.' + SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel.metadata.changeTimestamp.name);
			paramData.customerCategoryStructureId = vm.get('detailData.' + SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel.metadata.customerCategoryStructureId.name);
		}

		/** @type {SDBP.admin.customer.ChangedCustomerCategoryStructureITO | SDBP.admin.customer.NewCustomerCategoryStructureITO} */
		return paramData;
	},

	onDelete: function () {
		let me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			params = {
				customerCategoryStructureId: vm.get('customerCategoryStructureId'),
				changeTimestamp: vm.get('detailData.' + SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel.metadata.changeTimestamp.name)
			};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'admin/customerCategory/deleteCustomerCategoryStructure.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (v.hasListener('datachanged')) {
							v.fireEvent('datachanged');
						}
						v.destroy();
					})
					.always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onBtnCopy: function () {
		const id = this.getViewModel().get('customerCategoryStructureId');
		SDBP.MainTabPanel.openCustomerCategoryStructureDetail(null, BC.utils.BehaviorUtils.modes.create, id);
	},

	/**
	 *
	 * @param {String} customerCategoryId
	 * @param {Boolean} channel
	 * @param {String} [dialogMode]
	 * @param {String} [parentCustomerCategoryId]
	 */
	openCustomerCategoryStructureMemberDialog: function (customerCategoryId, channel, dialogMode = BC.utils.BehaviorUtils.modes.view/*, parentCustomerCategoryId*/) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let dlg = v.add({
			xtype: 'sdbpCustomerCategoryStructureMemberDialog',
			viewModel: {
				data: {
					dialogMode: dialogMode,
					parentCustomerCategoryId: vm.get('parentCustomerCategoryId'),
					isCustomerCategoryChannel: channel,
					detailData: {
						customerCategoryId: customerCategoryId,
					}
				}
			},
			listeners: {
				memberModificationResult: 'onMemberModificationResult'
			}
		});
		dlg.show();
	},

	/**
	 * @param {SDBP.admin.customer.CustomerCategoryStructureMemberModificationResultOTO} memberModificationResult
	 */
	onMemberModificationResult: function (memberModificationResult) {
		this.updateMemberList(memberModificationResult.customerCategoryStructureMemberList);
	},


	/**
	 * @param {Ext.menu.Item} item
	 * @param {Ext.event.Event} e
	 */
	onCreateChannel: function (item, e) {
		const me = this,
			vm = me.getViewModel();

		this.openCustomerCategoryStructureMemberDialog(vm.get('contextMenuNode').data.customerCategoryId, true, BC.utils.BehaviorUtils.modes.create);
	},


	/**
	 * @param {Ext.menu.Item} item
	 * @param {Ext.event.Event} e
	 */
	onCreateCategorie: function (item, e) {
		const me = this,
			vm = me.getViewModel();

		this.openCustomerCategoryStructureMemberDialog(vm.get('contextMenuNode').data.customerCategoryId, false, BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {Ext.menu.Item} item
	 * @param {Ext.event.Event} e
	 */
	onOpenContextMenuDialogEdit: function (item, e) {
		const me = this,
			vm = me.getViewModel();

		this.openCustomerCategoryStructureMemberDialog(vm.get('contextMenuNode').data.customerCategoryId, vm.get('contextMenuNode').data.channel, BC.utils.BehaviorUtils.modes.edit);
	},


	/**
	 * @param {Ext.menu.Item} item
	 * @param {Ext.event.Event} e
	 */
	onShowInvalidListMembers: function (item, e) {
		// const me = this,
		// 	v = me.getView(),
		// 	vm = me.getViewModel();

		BC.utils.MessageUtils.showNotYetImplementedWarning();
	},

	/**
	 * @param {Ext.menu.Item} item
	 * @param {Ext.event.Event} e
	 */
	onDeleteListMember: function (item, e) {
		// const me = this,
		// 	v = me.getView(),
		// 	vm = me.getViewModel();

		BC.utils.MessageUtils.showNotYetImplementedWarning();
	},

	/**
	 * @param {Ext.view.Table} cmp
	 * @param {HTMLElement} td
	 * @param {Number} cellIndex
	 * @param {SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel} node
	 * @param {HTMLElement} tr
	 * @param {Number} rowIndex
	 * @param {Ext.event.Event} e
	 */
	onTreePanelContextMenu: function (cmp, td, cellIndex, node, tr, rowIndex, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			m = SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel.metadata;

		if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}

		if (node.get(m.customerCategoryStructureMemberCreationPermissionLevel.name) == null &&
			node.get(m.customerCategoryStructureMemberDeletionPermissionLevel.name) == null &&
			node.get(m.customerCategoryStructureMemberModificationPermissionLevel.name) == null) {
			return false;
		}

		if (BC.utils.BehaviorUtils.isHidden(node.get(m.customerCategoryStructureMemberCreationPermissionLevel.name)) &&
			BC.utils.BehaviorUtils.isHidden(node.get(m.customerCategoryStructureMemberDeletionPermissionLevel.name)) &&
			BC.utils.BehaviorUtils.isHidden(node.get(m.customerCategoryStructureMemberModificationPermissionLevel.name))) {
			return false;
		}

		e.preventDefault();
		e.stopPropagation();

		vm.set('contextMenuNode', node);
		vm.set('customerCategoryId', node.get(SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel.metadata.customerCategoryId.name));


		//set permission levels
		vm.set('customerCategoryStructureMemberCreationPermissionLevel', node.get(SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel.metadata.customerCategoryStructureMemberCreationPermissionLevel.name));
		vm.set('customerCategoryStructureMemberDeletionPermissionLevel', node.get(SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel.metadata.customerCategoryStructureMemberDeletionPermissionLevel.name));
		vm.set('customerCategoryStructureMemberModificationPermissionLevel', node.get(SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel.metadata.customerCategoryStructureMemberModificationPermissionLevel.name));

		v.getTreepanelContextMenu().showAt(e.getXY());

		v.getTreepanelContextMenu().parentCustomerCategoryId = (node.get('channel'))
			? node.getId()
			: node.get('parentId');
		vm.set('parentCustomerCategoryId', (node.get('channel')) ? node.getId() : node.get('parentId'));

	},

	onBtnStructurePlanning: function () {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'sdbpStructurePlanningLevelDialog'
		});
		dlg.show();
	},

	/**
	 * @param {Ext.view.Table} component
	 * @param {HTMLElement} td
	 * @param {Number} cellIndex
	 * @param {SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel} record
	 * @param {HTMLElement} tr
	 * @param {Number} rowIndex
	 * @param {Ext.event.Event} e
	 */
	onTreeCellDoubleClick: function (component, td, cellIndex, record, tr, rowIndex, e) {
		this.openCustomerCategoryStructureMemberDialog(record.getId(), record.get(SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel.metadata.channel.name));
	},

	/**
	 *
	 * @param node - HTMLElement - The grid view node if any over which the cursor was positioned.
	 * @param data - The data object gathered at mousedown time by the cooperating Ext.dd.DragZone's getDragData method. It contains copy, view, ddel, item & records
	 * @param overModel - The Model over which the drop gesture took place
	 * @param dropPosition - "before" or "after" depending on whether the cursor is above or below the mid-line of the node.
	 * @param dropHandlers - This parameter allows the developer to control when the drop action takes place. It is useful if any asynchronous processing needs to be completed before performing the drop.
	 */
	onBeforeDrop: function (node, data, overModel, dropPosition, dropHandlers) {
		const me = this,
			vm = me.getViewModel(),
			mode = vm.get('tabMode');

		dropHandlers.wait = true;

		if (mode === BC.utils.BehaviorUtils.modes.view) {
			dropHandlers.cancelDrop();
		} else {

			//we can not drop record before the very first item - "Kanalstruktur"
			if (dropPosition === 'before' && overModel.parentNode.getId() === null) {
				dropHandlers.cancelDrop();
				return false;
			}
			const isSourceChannel = data.records[0].data.channel,
				isTargetChannel = overModel.data.channel;
			if (!isSourceChannel) {
				dropHandlers.processDrop();
			} else if (isTargetChannel) {
				dropHandlers.processDrop();
			} else {
				dropHandlers.cancelDrop();
			}
			dropHandlers.cancelDrop();
		}
	},
	/**
	 *
	 * @param {HTMLElement} node The {@link Ext.grid.View GridView} node **if any** over
	 * which the cursor was positioned.
	 * @param {Object} data The data object gathered at mousedown time by the
	 * cooperating
	 * @param {Ext.data.Model} overModel The Model over which the drop gesture took
	 * place.
	 *
	 * @param {String} dropPosition `"before"` or `"after"` depending on whether the
	 * cursor is above or below the mid-line of the node.
	 */
	onDrop: function (node, data, overModel, dropPosition) {
		this.orderCustomerCategoryStructureMembers(data.records[0].parentNode);
	},


	/**
	 * @param {SDBP.admin.customer.CustomerCategoryStructureMemberItemOTO[]} memberList
	 * @return {*}
	 */
	updateMemberList: function (memberList) {
		const vm = this.getViewModel();

		//mnozina rozbalenych id isChannel=tru && expanded=true


		const list = this.processCustomerCategoryStructureMemberList(memberList);
		vm.getStore('treeStore').setRoot({
			children: list,
			expanded: true
		});
	},


});