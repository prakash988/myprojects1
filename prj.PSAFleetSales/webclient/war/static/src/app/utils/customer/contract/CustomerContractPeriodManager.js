/**
 * Customer Contract Period Manager - it caches contract periods
 *
 * @author petr.darbujan
 * @since 09.05.2018
 */
Ext.define('PSAFS.utils.customer.contract.CustomerContractPeriodManager', {
	alias: 'widget.psafsCustomerContractPeriodManager',

	mixins: [
		'Ext.mixin.Observable'
		//'Ext.mixin.Bindable'
	],

	requires: [
		'BC.utils.RequestUtils',
		'Ext.util.MixedCollection'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.contract.CustomerContractPeriodOTOModel'
	],

	/**
	 * @typedef {Object} PSAFS.utils.customer.contract.CustomerContractPeriodItem
	 * @property {String} mode, {@link BC.utils.BehaviorUtils.modes}
	 * @property {String} contractPeriodId
	 * @property {PSAFS.customer.contract.CustomerContractBonusOTO / null} customerContractBonusOTO
	 * @property {PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel[]/PSAFS.customer.contract.CustomerContractCarModelBonusOTO[]} carModelBonusList
	 * @property {PSAFS.modelGen.customer.contract.CustomerContractSpecialBonusOTOModel[]/PSAFS.customer.contract.CustomerContractSpecialBonusOTO[]} specialBonusList
	 * @property {String} customerContractConditionCarModelId
	 * @property {Boolean} isSplitResult
	 * @property {Boolean} isNew
	 * @property {Date} splitDate
	 */

	/**
	 * @event select
	 * Fires when a period item is found in the cache or loaded into  the cache.
	 * @param {PSAFS.utils.customer.contract.CustomerContractPeriodItem} value The value of the added item.
	 */

	config: {
		customerId: null,
		customerContractId: null,
		tContext: null,
		mandantContext: null,
		isSomePeriodSplit: false,
		viewModel: null
	},

	/**
	 * @type {Ext.util.MixedCollection}
	 * @private
	 */
	periodCache: null,


	constructor: function (config) {
		//this.initConfig();
		this.callParent(arguments);
		this.mixins.observable.constructor.call(this, config);
		this.periodCache = new Ext.util.MixedCollection();
	},

	get: function (periodId) {
		return this.periodCache.get(periodId);
	},

	/**
	 * @param {String} periodId
	 */
	select: function (periodId) {
		(this.periodCache.containsKey(periodId))
			? this.fireEvent('select', this.periodCache.get(periodId))
			: this.loadPeriods([periodId], true);
	},

	/**
	 * @param {PSAFS.customer.contract.CustomerContractBonusOTO} customerContractBonusOTO
	 * @param {Boolean} select
	 */
	add: function (customerContractBonusOTO, select) {
		var periodItem;
		if (!customerContractBonusOTO.contractPeriod) {  //customer without contract
			periodItem = this.createCustomerContractPeriodItem(customerContractBonusOTO);
		} else if (!this.periodCache.containsKey(customerContractBonusOTO.contractPeriod.id)) {
			periodItem = this.createCustomerContractPeriodItem(customerContractBonusOTO);
			this.periodCache.add(periodItem.contractPeriodId, periodItem);
		}

		if (select) {
			this.fireEvent('select', periodItem);
		}
	},

	/**
	 * @private
	 * @param {String[]} periodIds
	 * @param {boolean} preselect - flag: whether given period should be selected when i
	 */
	loadPeriods: function (periodIds, preselect) {
		var me = this,
			params = {
				//customerContractId: this.getCustomerContractId(),
				customerContractId: this.getViewModel().get('customerContractId'),
				customerContractPeriodIds: periodIds,
				mandantContext: this.getMandantContext()
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerContractBonusList.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: me.getTContext(),
				context: {
					mandantContext: me.getMandantContext()
				}
			})
			.then(function (result) {
					/** @type {PSAFS.customer.contract.CustomerContractBonusOTO[]} data */
					var data = result.data;

					if (result.success && data) {
						for (var i = 0; i < data.length; i++) {
							var periodItem = me.createCustomerContractPeriodItem(data[i]);
							me.periodCache.add(periodItem.contractPeriodId, periodItem);
							if (preselect && data.length === 1) {
								me.select(periodIds[i]);
							}
						}
					}
				}
			)
			//.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * Loads all not yet loaded periods of given customer contract
	 * @param {PSAFS.customer.contract.CustomerContractPeriodOTO[]} periods
	 */
	loadNotLoadedPeriods: function (periods) {
		var periodIds;
		if (periods && periods.length > 1) {
			periodIds = [];
			for (var i = 0; i < periods.length; i++) {
				if (!this.periodCache.containsKey(periods[i].id)) {
					periodIds.push(periods[i].id);
				}
			}
			if (periodIds.length > 0) {
				this.loadPeriods(periodIds, false);
			}
		}
	},

	/**
	 *
	 * @param {PSAFS.customer.contract.CustomerContractBonusOTO} customerContractBonusOTO
	 * @param {Date} splitDate
	 * @return {PSAFS.utils.customer.contract.CustomerContractPeriodItem}
	 */
	createCustomerContractPeriodItem: function (customerContractBonusOTO, splitDate) {
		/** @type {PSAFS.utils.customer.contract.CustomerContractPeriodItem} */
		var r = {};

		this.flattenAdvertisingSubsidyMap(customerContractBonusOTO.carModelBonusList);

		r.contractPeriodId = (customerContractBonusOTO.contractPeriod) ? customerContractBonusOTO.contractPeriod.id : null;
		r.customerContractBonusOTO = customerContractBonusOTO;
		r.carModelBonusList = customerContractBonusOTO.carModelBonusList;
		r.specialBonusList = customerContractBonusOTO.customerContractSpecialBonusList;
		r.isSplitResult = splitDate ? true : false;
		r.isNew = (r.isSplitResult || r.contractPeriodId === 'NEW');
		r.splitDate = splitDate;
		r.mode = (r.isNew)
			? BC.utils.BehaviorUtils.modes.create
			: BC.utils.BehaviorUtils.modes.view;

		return r;
	},

	advertisingSubsidy: function (isSupported) {
		var me = this;
		this.periodCache.each(
			/** @param {PSAFS.utils.customer.contract.CustomerContractPeriodItem} item*/
			function (item) {
				item.customerContractBonusOTO.advertisingSubsidySupported = isSupported;
			}, me);
	},

	/**
	 * Backups given periodItem.
	 * @param {PSAFS.utils.customer.contract.CustomerContractPeriodItem} periodItem
	 * */
	backupPeriod: function (periodItem) {
		this.periodCache.replace(periodItem.contractPeriodId, periodItem);

	},

	clear: function () {
		this.periodCache.clear();
	},


	/**
	 * @param {PSAFS.customer.contract.CustomerContractCarModelBonusOTO[]} carModels
	 * @private
	 */
	flattenAdvertisingSubsidyMap: function (carModels) {
		for (var i = 0; i < carModels.length; i++) {
			if (carModels[i].advertisingSubsidyMap) {
				var advertisingSubsidyMap = carModels[i].advertisingSubsidyMap;
				for (var item in advertisingSubsidyMap) {
					if (!Ext.isEmpty(item) && Ext.isEmpty(carModels[item])) {
						carModels[i][item] = advertisingSubsidyMap[item];
					}
				}
			}
		}
	},

	/**
	 * Updates the value of a given column in all records in carModelBonusList for all periods
	 * If column doesn't exist column will created
	 * @param {String} columnName
	 * @param {String|Number} [newValue]
	 */
	updateColumnInAllPeriods: function (columnName, newValue) {
		this.periodCache.each(
			/** @param {PSAFS.utils.customer.contract.CustomerContractPeriodItem} periodItem */
			function (periodItem) {
				var item;
				for (var i = 0; i < periodItem.carModelBonusList.length; i++) {
					item = periodItem.carModelBonusList[i];
					if (item.isModel) {
						item.set(columnName, newValue);
						item.commit();
					} else {
						item[columnName] = newValue;
					}
				}
			});
	},

	/**
	 * removes a given column from all records in carModelBonusList for all periods
	 * @param {String} columnName
	 */
	removeColumnFromAllPeriods: function (columnName) {
		this.periodCache.each(
			/** @param {PSAFS.utils.customer.contract.CustomerContractPeriodItem} periodItem */
			function (periodItem) {
				var item;
				for (var i = 0; i < periodItem.carModelBonusList.length; i++) {
					item = periodItem.carModelBonusList[i];
					if (item.isModel) {
						item.remove(columnName);
						item.commit();
					} else {
						if (item.hasOwnProperty(columnName)) {
							delete item.columnName;
						}
					}
				}
			});
	},

	/**
	 *
	 * @param {PSAFS.customer.contract.CustomerContractSpecialBonusOTO[]} list
	 * @return {Object}
	 */
	customerContractSpecialBonusListToTree: function (list) {
		var r = {};
		if (Ext.isEmpty(list)) {
			return r;
		}

		for (var i = 0; i < list.length; i++) {
		}
	},

	/**
	 *
	 * @param periodId
	 * @param {PSAFS.customer.contract.CustomerContractAdvertisingSubsidyDataITO} advertisingSubsidyData
	 * @param {PSAFS.customer.contract.CustomerContractBonusITO} bonus
	 * @param {Date} splitDate
	 */
	splitPeriod: function (periodId, advertisingSubsidyData, bonus, splitDate) {
		var me = this,
			vm = me.getViewModel(),
			v = vm.getView(),
			params = {};

		v.setLoading(true);

		Ext.apply(params, bonus, advertisingSubsidyData);
		params.mandantContext = me.getMandantContext();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readNewCustomerContractPeriodForModification.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: me.getTContext(),
				method: "POST",
				context: {
					mandantContext: me.getMandantContext()
				}
			})
			.then(function (result) {
					var periodItem, contractPeriodStore,
						/** @type {PSAFS.customer.contract.NewCustomerContractPeriodForModificationOTO} data */
						data = result.data;

					/* message ------------------------------------------------------------------------------------ */

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox({
							msg: data.message.text,
							type: data.message.messageType || BC.utils.MessageUtils.types.ERROR
						});
					}

					if (!data.newCustomerContractPeriodCreated) {
						return;
					}

					/*update of the affected period by fresh data from BL ------------------------------------------ */
					/* periodListUpdatePeriodsText */
					contractPeriodStore = vm.getStore('contractPeriodStore');
					contractPeriodStore.getById(periodId).set(
						PSAFS.modelGen.customer.contract.CustomerContractPeriodOTOModel.metadata.text,
						data.affectedCustomerContractBonus.contractPeriod.text
					);

					periodItem = me.createCustomerContractPeriodItem(data.affectedCustomerContractBonus);
					periodItem.mode = vm.get('customerContractBonusMode');
					me.backupPeriod(periodItem);

					//me.select(data.customerContractBonus.contractPeriod.id);


					/* Split success ------------------------------------------------------------------------------- */
					if (data.newCustomerContractPeriodCreated) {
						vm.set('isPeriodSplit', true);

						v.lookupReference('validUntil').setDisabled(true);
						v.lookupReference('validUntil').setDisabled(true);
						v.lookupReference('contractType').setDisabled(true);

						/* Add new period into an available period list (combobox) */
						if (Ext.isEmpty(data.customerContractBonus.contractPeriod.id)) {
							data.customerContractBonus.contractPeriod.id = 'SPLIT';

							for (var i = 0; i < data.customerContractBonus.availableContractPeriodList.length; i++) {
								if (data.customerContractBonus.availableContractPeriodList[i].id === null) {
									data.customerContractBonus.availableContractPeriodList[i].id = 'SPLIT';
									break;
								}
							}

						}
						var contractPeriodRecord = contractPeriodStore.insert(contractPeriodStore.indexOfId(periodId), data.customerContractBonus.contractPeriod);
						if (contractPeriodRecord && contractPeriodRecord.length === 1) {
							contractPeriodRecord = contractPeriodRecord[0]
						} else {
							throw 'Missing: newContractPeriodRecord';  // it shouldn't happened
						}

						periodItem = me.createCustomerContractPeriodItem(data.customerContractBonus, splitDate);
						periodItem.mode = BC.utils.BehaviorUtils.modes.create;
						me.periodCache.add(periodItem.contractPeriodId, periodItem);
						me.fireEvent('select', me.periodCache.get(periodItem.contractPeriodId));

						BC.utils.MessageUtils.showMsgBox({
							msg: PSAFS.i18n.text.customer.contract.PERIOD_HAS_BEEN_DIVIDED,
							type: BC.utils.MessageUtils.types.INFO
						});
					}
				}
			)
			.always(v.setLoading.bind(v, false))
			.done();
	}
});