/**
 * Protocol Detail Tab Controller
 *
 * @author priyanka.khatawate
 * @since 30-09-2020
 */
Ext.define('PSAFS.view.protocol.detail.ProtocolDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolDetailTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'PSAFS.view.protocol.detail.stateDialog.ProtocolStateModificationDialog'
	],

	uses: [
		'BC.i18n',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'PSAFS.modelGen.protocol.ProtocolDetailOTOModel',
		'PSAFS.view.protocol.detail.request.ProtocolRequestSubTab'
	],


	onRender: function () {
		this.getView().setLoading(true);
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		let params, url;

		if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.create) {
			url = 'protocol/readProtocolDetailForNew.json';
			params = { customerId: vm.get('customerId') };
		} else {
			url = 'protocol/readProtocolDetail.json';
			params = { protocolId: vm.get('protocolId') }
			if (vm.get('protocolRequestId')) {
				params['protocolRequestId'] = vm.get('protocolRequestId');
			}
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.ProtocolDetailOTO} data */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('protocolRecord', data);
						if (vm.get('showMessageList') && !Ext.isEmpty(data.messageList)) {
							me.showMessageList(data.messageList);
						}
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {BC.MessageOTO[]} messageList
	 * @param {number} [position]
	 * @private
	 */
	showMessageList: function (messageList, position = 0) {
		let me = this;
		if (messageList.length > position) {
			const msg = messageList[position];

			BC.utils.MessageUtils.showMsgBox(
				{
					msg: msg.text,
					type: msg.messageType.id
				}, function () {
					me.showMessageList(messageList, position + 1);
				});
		} else {
			me.getViewModel().set('showMessageList', false);
		}
	},


	/**
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {
		const view = this.getView();

		if (view.hasListener('datachanged')) {
			view.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh();
	},

	/**
	 * After a change request has been processed (approved/rejected) we show tab "Discount lines"   //PSAFSI-683
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onProtocolRequestSubTabDataChanged: function (dataChangedArgs) {
		const view = this.getView();
		if (dataChangedArgs === PSAFS.EnumMetadata.protocol.ProtocolRequestState.constants.APPROVED.name || dataChangedArgs === PSAFS.EnumMetadata.protocol.ProtocolRequestState.constants.REJECTED.name) {
			this.getViewModel().set('defaultActiveTab', {
				tabPermissionName: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.viewProtocolDiscountDataPermissionLevel.name,
			});
		}
		this.getViewModel().notify();
		this.onSlaveTabDataChanged(dataChangedArgs);
	},

	/**
	 * @param {PSAFS.protocol.base.ProtocolCreationResultOTO} dataChangedArgs
	 */
	onProtocolBaseDataChanged: function (dataChangedArgs) {
		const vm = this.getViewModel();
		if (Ext.isObject(dataChangedArgs)) {
			if (dataChangedArgs.protocolId) {  // for modification there is no new protocolId
				vm.set('protocolId', dataChangedArgs.protocolId);
			}
			if (dataChangedArgs.transactionId) {
				vm.set('defaultActiveTab', {
					tabPermissionName: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.viewProtocolDiscountDataPermissionLevel.name,
					viewModel: {
						data: {
							transactionId: dataChangedArgs.transactionId,
							protocolDiscountSubTabMode: BC.utils.BehaviorUtils.modes.edit
						}
					}
				});
			}
			vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
		}
		this.onSlaveTabDataChanged(dataChangedArgs);
	},

	/**
	 * @param {PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab} subTab
	 */
	onProtocolBaseDataBeforeRender: function (subTab) {
		const vm = this.getViewModel();
		if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.create) {
			subTab.getViewModel().set('customerId', vm.get('customerId'));
			subTab.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.create);
		}

	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onProtocolDelete: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				v.setLoading();

				const params = {
					protocolId: vm.get('protocolId'),
					changeTimestamp: vm.get('protocolRecord.changeTimestamp')
				};

				BC.utils.RequestUtils
					.ajax({
						url: 'protocol/deleteProtocol.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
					})
					.then(function (result) {
						if (result.success) {

							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}
							v.destroy();
						}

					}).always(v.setLoading.bind(v, false))
					.done();
			}
		});

	},

	onProtocolHistory: function () {
		const me = this,
			vm = me.getViewModel(),
			protocolId = vm.get('protocolId');
		PSAFS.MainTabPanel.openProtocolHistoryDetailTab(protocolId, vm.get("protocolRecord." + PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolCode.name));
	},

	/**
	 * @param {PSAFS.protocol.request.ProtocolRequestViewDescriptorOTO} protocolRequest
	 */
	onNewProtocolRequest: function (protocolRequest) {
		this.getViewModel().set('defaultActiveTab', {
			tabPermissionName: protocolRequest.protocolRequestIdent,
			viewModel: {
				data: {
					protocolRequestId: protocolRequest.protocolRequestId,
					subTabTitle: protocolRequest.title
				}
			}
		});
		this.onRefresh();
	},

	/**
	 * @private
	 * @param {PSAFS.protocol.request.ProtocolRequestViewDescriptorOTO[]} protocolRequestList
	 * @param {String} protocolRequestIdent
	 * @returns {boolean}
	 */
	protocolRequestListContains: function (protocolRequestList, protocolRequestIdent) {
		let r = false;
		for (let i = 0; i < protocolRequestList.length; i++) {
			if (protocolRequestList[i].protocolRequestIdent === protocolRequestIdent) {
				r = true;
				break;
			}
		}
		return r;
	},

	/**
	 * @param {BC.view.tab.SlaveTabPanel} subTabPanel
	 */
	onSubTabReconfigure: function (subTabPanel) {
		const me = this,
			vm = this.getViewModel();

		/** @type{PSAFS.protocol.ProtocolDetailOTO} data */
		const protocolDetail = vm.get('protocolRecord');
		/** @type{PSAFS.protocol.request.ProtocolRequestViewDescriptorOTO[]} data */
		const protocolRequestList = protocolDetail.protocolRequestList;

		if (!Ext.isEmpty(protocolRequestList)) {
			const protocolRequestId = vm.get('protocolRequestId');
			subTabPanel.items.each(function (tab) {
				if (tab.protocolRequestSubTab && !me.protocolRequestListContains(protocolRequestList, tab.tabPermissionName)) {
					subTabPanel.remove(tab);
				}
			});
			for (let i = 0; i < protocolRequestList.length; i++) {
				subTabPanel.manageTab({
						xtype: 'psafsProtocolRequestSubTab',
						tabPermissionName: protocolRequestList[i].protocolRequestIdent,
						protocolRequestSubTab: true,  //flag that identifies the tab as "dynamic protocol request subTab
						title: protocolRequestList[i].title,
						viewModel: {
							data: {
								protocolRequestId: protocolRequestList[i].protocolRequestId
							}
						},
						listeners: {
							datachanged: 'onProtocolRequestSubTabDataChanged',
							protocolrequestchanged: 'onProtocolRequestChanged'
						}
					},
					BC.EnumMetadata.permissionLevel.constants.ENABLED.name);

				//add cls to REQUEST_FOR_CANCELLATION
				if (protocolRequestList[i].protocolRequestType.id === PSAFS.EnumMetadata.protocol.ProtocolRequestType.constants.REQUEST_FOR_CANCELLATION.name) {
					subTabPanel.items.items[subTabPanel.items.length - 1].tab.addCls('cancellation_tab')
				}

				if (protocolRequestId && protocolRequestId === protocolRequestList[i].protocolRequestId) {
					subTabPanel.setDefaultActiveTab({
						tabPermissionName: protocolRequestList[i].protocolRequestIdent,
					});
				}
			}
		} else {
			subTabPanel.items.each(function (tab) {
				if (tab.protocolRequestSubTab) {
					//fix for PSAFSI-2024: the setting "Container.removingAll=true"  avoids the situation when the tabPanel on-tab-remove activates the nearest tab
					subTabPanel.removingAll = true;
					subTabPanel.remove(tab);
					subTabPanel.removingAll = false;
				}
			});
			if (!Ext.isEmpty(subTabPanel.getDefaultActiveTab()) && subTabPanel.getDefaultActiveTab().tabPermissionName) {
				subTabPanel.setActiveTab(subTabPanel.getSlaveTab(subTabPanel.getDefaultActiveTab().tabPermissionName));
			}
		}
		vm.set('protocolRequestId', null);
	},
	/**
	 * @param {String} value
	 * @returns {String}
	 * @private
	 */
	customerLegalNameRenderer: function (value) {
		/** @type{PSAFS.protocol.ProtocolDetailOTO} data */
		const protocolRecord = this.getViewModel().get('protocolRecord');

		return (protocolRecord && BC.utils.BehaviorUtils.isEnabled(protocolRecord.viewCustomerPermissionLevel))
			? BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openCustomerDetailTab(protocolRecord.customerId);
			})
			: value;
	},

	onProtocolRequestChanged: function (protocolId, protocolRequestId, oldProtocolRequestId) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		vm.set('defaultActiveTab', null);
		v.down('bcSlaveTabPanel').setActiveTab(null);

		if (vm.get('protocolId') !== protocolId) {
			v.down('bcSlaveTabPanel').removeAll();
		}

		vm.set('protocolId', protocolId);
		vm.set('protocolRequestId', protocolRequestId);

		/** @type{PSAFS.protocol.ProtocolDetailOTO} data */
		const protocolDetail = vm.get('protocolRecord');
		/** @type{PSAFS.protocol.request.ProtocolRequestViewDescriptorOTO[]} data */
		const protocolRequestList = protocolDetail.protocolRequestList;
		if (!Ext.isEmpty(protocolRequestList)) {
			let newProtocolRequestList = [];
			for (let i = 0; i < protocolRequestList.length; i++) {
				if (protocolRequestList[i].protocolRequestId !== oldProtocolRequestId) {
					newProtocolRequestList.push(protocolRequestList[i]);
				}
			}
			vm.set('protocolRecord.protocolRequestList', newProtocolRequestList);
		}
		v.fireEvent('datachanged');
		me.onRefresh();
	},

	protocolStateButtonClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.add({
				xtype: 'psafsProtocolStateModificationDialog', listeners: {
					datachanged: function () {
						v.fireEvent('datachanged');
						me.onRefresh();
					}
				}
			});

		dlg.show();
		dlg.initDialog(vm.get('protocolId'));
	},

	externalSystemDataExport: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading();

		BC.utils.RequestUtils.ajax({
			url: 'protocol/scheduleExternalSystemProtocolDataExport.json',
			tContext: vm.get('tContext'),
			params: {
				protocolId: vm.get('protocolId'),
			},
		}).then(function (result) {
			if (result.success) {
				me.onRefresh();
			}
		}).always(v.setLoading.bind(v, false))
			.done();
	}

});