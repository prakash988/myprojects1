/**
 * CustomerAddressBodyController
 *
 * @author Sreeraj Rajappan
 * @since 09-01-2018
 */

Ext.define('PSAFS.view.customer.address.CustomerAddressBodyController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerAddressBodyController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'PSAFS.i18n'
	],

	// init: function () {
	// 	var me = this;
	// 	this.getViewModel().bind('{customerAddressData}', function (customerAddressData) {
	// 		if (customerAddressData) {
	// 			me.createGMapView(customerAddressData)
	// 		}
	// 	})
	// },

	// reloadMap: function () {
	// 	var customerAddressData = this.getViewModel().get('customerAddressData');
	//
	// 	if (customerAddressData) {
	// 		this.createGMapView(customerAddressData)
	// 	}
	// },

	isFormValid: function (form) {
		var isValid = true,
			fields = form.getForm().getFields();

		fields.each(function (field) {
			if (!field.isHidden || (field.isHidden && !field.isHidden())) {
				isValid = isValid && field.isValid();
			}
		});

		return isValid;
	},

	createChangedCustomerAddressDataITO: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerAddressDataOTO} customerAddressData
			 */
			customerAddressData = vm.get('customerAddressData'),
			/**
			 * @type{PSAFS.customer.ChangedCustomerAddressDataITO} params
			 */
			params = {},
			emailSupportType = customerAddressData.emailSupportType,
			noEmailReason = customerAddressData.noEmailReason;

		if (!me.isFormValid(v)) {
			BC.utils.MessageUtils.showFormIsInvalid({ mandantContext: vm.get('mandantContext') });
			PSAFS.MainTabPanel.getActiveTab().setLoading(false);
			return;
		}

		Ext.isEmpty(customerAddressData.email) ? emailSupportType = null : noEmailReason = null;

		params.street = customerAddressData.street;
		params.changeTimestamp = customerAddressData.changeTimestamp;
		params.city = customerAddressData.city;
		params.customerId = customerAddressData.customerId;
		params.customerName = customerAddressData.customerName;
		params.customerOriginId = Ext.isObject(customerAddressData.customerOrigin) ? customerAddressData.customerOrigin.id : customerAddressData.customerOrigin;
		params.customerType = customerAddressData.customerType;
		params.email = customerAddressData.email;
		params.emailSupportType = emailSupportType;
		params.fax = customerAddressData.fax;
		params.noEmailReason = noEmailReason;
		params.phone = customerAddressData.phone;
		params.streetNumber = customerAddressData.streetNumber;
		params.www = customerAddressData.www;
		params.zip = customerAddressData.zip;
		params.customerNationalIdent = customerAddressData.customerNationalIdent;
		params['mandantContext'] = vm.get('mandantContext');

		return params;
	},

	onBusinessCustomerNumberRender: function (val) {
		val = val || '';
		return '<strong>' + val + '</strong>'
	},

	onCustomerGroupChange: function (combo, newVal, oldVal) {
		var vm = this.getViewModel(),
			customerOriginListStore = vm.getStore('customerOriginListStore');

		if (newVal && oldVal) {
			vm.set('selectedCustomerOrigin', null);

			if (!Ext.isEmpty(customerOriginListStore)) {
				customerOriginListStore.reload({
					params: {
						customerOriginGroupId: newVal
					}
				})
			}
		}
	},

	urlRenderer: function (value) {
		if (this.getView().lookupReference('wwwTextField').validate() && !Ext.isEmpty(value)) {
			return '<a href="' + value + '" target="_blank">' + value + '</a>';
		}
		else {
			return value
		}
	},

	// /**
	//  * @param {PSAFS.customer.CustomerAddressDataOTO} data
	//  */
	// createGMapView: function (data) {
	// 	var v = this.getView(),
	// 		geoCoder = new google.maps.Geocoder(),
	// 		location = {},
	// 		mapHolder = v.lookupReference('mapHolder'),
	// 		mapPanel = {
	// 			xtype: 'gmappanel',
	// 			width: 550,
	// 			height: 300,
	// 			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
	// 			mapOptions: {
	// 				mapTypeId: google.maps.MapTypeId.HYBRID,
	// 				zoom: 10
	// 			}
	// 		},
	// 		mapErrorMessage = {
	// 			xtype: 'displayfield',
	// 			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
	// 			defaultBindProperty: null,
	// 			margin: 25,
	// 			value: '<span style="color: red;">' + PSAFS.i18n.text.common.msg.MISSINGDATAINGOOGLEMAPS + '</span>'
	// 		},
	// 		geoCodeAddr = Ext.String.format('{0} {1}, {2}', data.street, data.streetNumber, data.city),
	// 		title = Ext.String.format('{0} ({1})', data.customerName, geoCodeAddr);
	//
	// 	geoCoder.geocode({
	// 		'address': geoCodeAddr
	// 	}, function (results, status) {
	// 		if (status === google.maps.GeocoderStatus.OK) {
	//
	// 			location.lat = results[0].geometry.location.lat();
	// 			location.lng = results[0].geometry.location.lng();
	//
	// 			var mapData = {
	// 				geoCodeAddr: geoCodeAddr,
	// 				lat: location.lat,
	// 				lng: location.lng,
	// 				marker: {
	// 					title: title
	// 				}
	// 			};
	//
	// 			if (mapHolder.items.length !== 0) {
	// 				mapHolder.items.each(function (item) {
	// 					this.remove(item, true); //remove all items from DOM including error message holder!
	// 				}, mapHolder);
	// 			}
	// 			mapPanel.center = mapData;
	// 			mapHolder.add(mapPanel);
	//
	// 			mapHolder.child('gmappanel').onBoxReady();
	//
	// 		} else {
	// 			if (mapHolder.items.length !== 0) {
	// 				mapHolder.items.each(function (item) {
	// 					this.remove(item, true); //remove all items from DOM including error message holder!
	// 				}, mapHolder);
	// 			}
	// 			//Error handling
	// 			mapErrorMessage.modeBehavior = BC.utils.BehaviorUtils.modeBehaviors.enabledForAll;
	// 			mapHolder.add(mapErrorMessage);
	// 		}
	// 	});
	//
	// 	mapHolder.setLoading(false);
	// }
});