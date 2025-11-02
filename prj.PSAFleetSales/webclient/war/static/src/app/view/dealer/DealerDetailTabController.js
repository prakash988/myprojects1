/**
 * Dealer Detail TabController
 *
 * @author Sreeraj Rajappan
 * @since 07-12-2017
 */
Ext.define('PSAFS.view.dealer.DealerDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsDealerDetailTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'Ext.form.field.Display',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerDetailOTOModel'
	],

	onRender: function () {
		this.getView().setLoading();
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = {
				dataId: vm.get('dealerId'),
				mandantContext: vm.get('mandantContext')
			};

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/readDealerDetail.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.dealer.DealerDetailOTO} data
				 */
				var data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('dealerRecord', data);
						vm.set('mandantContext', result.userContext);

						vm.set(PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.viewUsedCarDealerTypeNamePermissionLevel.name, data.viewUsedCarDealerTypeNamePermissionLevel);

						vm.set('linkedMandantDealer0', (data.otherMandantDealerLinks && data.otherMandantDealerLinks.otherMandantDataLinkList[0])
							? data.otherMandantDealerLinks.otherMandantDataLinkList[0]
							: null);
						vm.set('linkedMandantDealer1', (data.otherMandantDealerLinks && data.otherMandantDealerLinks.otherMandantDataLinkList[1])
							? data.otherMandantDealerLinks.otherMandantDataLinkList[1]
							: null);

						vm.notify();
						v.refreshMode();
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onShowMapBtnClick: function () {
		var vm = this.getViewModel(),
			data = vm.get('dealerRecord');

		this.createGMapView(data);
	},

	/**
	 *
	 * @param {PSAFS.dealer.DealerDetailOTO} data
	 */
	createGMapView: function (data) {
		var v = this.getView(),
			geoCoder = new google.maps.Geocoder(),
			location = {},
			dlg = v.getGMapDialog(),
			mapHolder = dlg.lookupReference('mapHolder'),
			mapPanel = {
				xtype: 'gmappanel',
				width: 650,
				height: 430,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				mapOptions: {
					mapTypeId: google.maps.MapTypeId.HYBRID,
					zoom: 10
				}
			},
			mapErrorMessage = {
				xtype: 'displayfield',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
				margin: 25,
				value: '<span style="color: red;">' + PSAFS.i18n.text.common.msg.MISSINGDATAINGOOGLEMAPS + '</span>'
			},
			geoCodeAddr = Ext.String.format('{0} {1}, {2}', data.street, data.streetNumber, data.city),
			title = Ext.String.format('{0} ({1})', data.dealerName, geoCodeAddr);

		dlg.show();

		geoCoder.geocode({
			'address': geoCodeAddr
		}, function (results, status) {
			if (status === google.maps.GeocoderStatus.OK) {

				location.lat = results[0].geometry.location.lat();
				location.lng = results[0].geometry.location.lng();

				var mapData = {
					geoCodeAddr: geoCodeAddr,
					lat: location.lat,
					lng: location.lng,
					marker: {
						title: title
					}
				};

				if (mapHolder.items.length !== 0) {
					mapHolder.items.each(function (item) {
						this.remove(item, true); //remove all items from DOM including error message holder!
					}, mapHolder);
				}
				mapPanel.center = mapData;
				mapHolder.add(mapPanel);

				mapHolder.child('gmappanel').onBoxReady();

			} else {
				if (mapHolder.items.length !== 0) {
					mapHolder.items.each(function (item) {
						this.remove(item, true); //remove all items from DOM including error message holder!
					}, mapHolder);
				}
				//Error handling
				mapErrorMessage.modeBehavior = BC.utils.BehaviorUtils.modeBehaviors.enabledForAll;
				mapHolder.add(mapErrorMessage);
			}
		});
	},

	/**
	 * @param {DataChanged} dataChangedArgs
	 */
	onDealerSlaveTabDataChanged: function (dataChangedArgs) {
		var view = this.getView();

		if (view.hasListener('datachanged')) {
			view.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh(dataChangedArgs);
	}
});