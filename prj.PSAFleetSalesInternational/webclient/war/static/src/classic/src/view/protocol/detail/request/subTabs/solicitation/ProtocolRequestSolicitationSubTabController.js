/**
 * Protocol Request Solicitation Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 01.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolRequestSolicitationSubTabController',

	requires: [
		'BC.utils.LinkUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.view.protocol.detail.request.subTabs.solicitation.dialog.ProtocolRequestSolicitationCarPoolTotalCountDialog'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			params = {
				protocolRequestId: vm.get('protocolRequestId')
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readProtocolRequestSolicitationData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.request.ProtocolRequestSolicitationDataOTO}
				 */
				const data = result.data;

				if (result.success && data) {

					vm.set('solicitationData', data);

					if (vm.get('protocolRequestData').protocolRequestType.id === PSAFS.EnumMetadata.protocol.ProtocolRequestType.constants.SOLICITATION.name) {
						if (data.carPoolData) {
							vm.set('carPoolGridHtml', me.createCarPoolGrid(data.carPoolData));
							if(data.carPoolData.carPoolTotalCountData){
								vm.set('solicitationData.carPoolData.carPoolTotalCountData.manualCarPoolCount',data.carPoolData.carPoolTotalCountData.carPoolTotalCount);
							}
						}
						if (data.externalCarPoolData) {
							vm.set('externalCarPoolGridHtml', me.createCarPoolGrid(data.externalCarPoolData));
						}

						if (data.contactPersonList) {
							vm.getStore('requestContactPersonGridStore').loadData(data.contactPersonList);
							if (data.contactPersonList.length) {
								me.lookupReference('contactPanel').setCollapsed(false);
							}
						}

						if (data.documentList) {
							vm.getStore('documentListStore').loadRawData(data.documentList);
							if (data.documentList.length) {
								me.lookupReference('attachmentPanel').setCollapsed(false);
							}
						}
					}
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	/**
	 * @param {PSAFS.protocol.request.ProtocolRequestCarPoolDataOTO} carPoolData to be rendered in "Car Pool committed by Dealer" & "CRM Car pool" grids
	 */
	createCarPoolGrid: function (carPoolData) {
		const me = this,
			vm = me.getViewModel();

		const carBrandList = carPoolData.carBrandList,
			totalItem = carPoolData.totalItem;

		let headerData = '';
		for (let i = 0; i < carBrandList.length; i++) {
			headerData = headerData + '<th>' + carPoolData.carBrandList[i].brandName + '</th>'
		}

		let passengerCarCountData = '';
		for (let i = 0; i < carBrandList.length; i++) {
			passengerCarCountData = passengerCarCountData + '<td>' + carPoolData.carBrandList[i].passengerCarCount + '</td>'
		}

		let commercialCarCountData = '';
		for (let i = 0; i < carBrandList.length; i++) {
			commercialCarCountData = commercialCarCountData + '<td>' + carPoolData.carBrandList[i].commercialCarCount + '</td>'
		}

		let totalCarCountData = '';
		for (let i = 0; i < carBrandList.length; i++) {
			totalCarCountData = totalCarCountData + '<td>' + carPoolData.carBrandList[i].totalCarCount + '</td>'
		}

		let passengerCarCount = totalItem.passengerCarCount == null ? "" : totalItem.passengerCarCount;
		let commercialCarCount = totalItem.commercialCarCount == null ? "" : totalItem.commercialCarCount;
		let totalCarCount = totalItem.totalCarCount == null ? "" : totalItem.totalCarCount;
		let gridHtml = '<table class="requestGridTableCls" style="border-spacing: 0;">' +
			'  <tr style="height:35px;">' +
			'    <th>' + PSAFS.i18n.text.protocol.request.carPool.grid.column.title.SEGMENT + '</th>' + headerData + '<th>' + PSAFS.i18n.text.protocol.request.carPool.grid.column.title.TOTAL + '</th>' +
			'  </tr>' +
			'  <tr>' +
			'    <td>' + PSAFS.i18n.text.protocol.request.carPool.grid.row.title.PASSANGER_CAR + '</td>' + passengerCarCountData + '<td>' + passengerCarCount + '</td>' +
			'  </tr>' +
			'  <tr>' +
			'    <td>' + PSAFS.i18n.text.protocol.request.carPool.grid.row.title.COMMERCIAL_CAR + '</td>' + commercialCarCountData + '<td>' + commercialCarCount + '</td>' +
			'  </tr>' +
			'  <tr>' +
			'    <td>' + PSAFS.i18n.text.protocol.request.carPool.grid.row.title.TOTAL + '</td>' + totalCarCountData + '<td>' + totalCarCount + '</td>' +
			'  </tr>' +
			'<table>';


		return gridHtml;
	},

	documentNameRenderer: function (value, cell, record) {
		if (value) {
			return BC.utils.LinkUtils.generateLink(value, BC.utils.ResourceUtils.downloadFile.bind(null,
				'system/readDocument.downmedia',
				{ docId: record.getId() },
				true
			));
		}
		return '';
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCarPoolTotalCountModificationClick: function (component, e) {

		const me = this,
			v = me.getView(),
			dlg = v.add({
				xtype: 'psafsProtocolRequestSolicitationCarPoolTotalCountDialog',
				listeners: {
					dialogOk: function () {
						me.onDialogOk(this)
					},
				}
			});

		dlg.show();
	},

	/**
	 * @param {psafsProtocolRequestSolicitationCarPoolTotalCountDialog} dialogView
	 */
	onDialogOk: function (dialogView) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			url = 'protocolRequest/modifyProtocolRequestSolicitationCarPoolTotalCount.json';

		let params = {
			protocolRequestId: vm.get('protocolRequestId'),
			carPoolTotalCount: vm.get('solicitationData.carPoolData.carPoolTotalCountData.manualCarPoolCount'),
			changeTimestamp: vm.get('protocolRequestData.changeTimestamp')
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					v.fireEvent('datachanged');
					dialogView.destroy();
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

});