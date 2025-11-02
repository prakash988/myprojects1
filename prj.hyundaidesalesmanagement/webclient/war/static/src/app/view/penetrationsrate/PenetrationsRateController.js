/**
 * PenetrationsRate Tab Controller
 */
Ext.define('HDSM.view.penetrationsrate.PenetrationsRateController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmPenetrationsRateController',

	requires: [
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils'
	],

	uses: [
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'Ext.util.Format'
	],

	init: function () {
		const me = this,
			vm = me.getViewModel();

		vm.bind('{selectedDate}', function (selectedDate) {
			vm.getStore('uebersichtStore').setRoot({ visible: false });
			vm.set('filterAnwendenDisabled', selectedDate == null);
		}, this);

		vm.bind({
			bindTo: '{selectedDate}',
			single: true
		}, function (selectedDate) {
			if (selectedDate) {
				setTimeout(function () {
					me.onRefresh();
				}, 0);
			}
		}, this);
	},


	onRender: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel();

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'penetrationsrate/getBasicInfo.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type HDSM.penetrationsRate.PenetrationsRateBasicInfoOTO */
				const data = result.data;

				if (result.success && data && data.defaultDate && data.possibleValues) {

					vm.set('filterData', data);

					if (vm.get('portletSelectedDate') /*&& vm.get('portletShowDelivered')*/) {
						vm.set('selectedDate', vm.get('portletSelectedDate'));
					} else {
						vm.set('selectedDate', data.defaultDate);
					}

					const selectedDateStoreData = [
						{ value: vm.get('selectedDate'), text: vm.get('selectedDate').replace(/ .*/, '') },
					]

					data.possibleValues.forEach(function (elem) {
						if (vm.get('selectedDate') === elem) {
							return;
						}
						selectedDateStoreData.push({ value: elem, text: elem.replace(/ .*/, '') })
					})

					vm.get('selectedDateStore').setData(selectedDateStoreData);
				}
				view.setLoading(false);
			})
			.done();
	},


	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = {
				aDate: vm.get('selectedDate'),
			};


		if (!view.down('bcFormPanel').isValid()) {
			// if filter form is not valid, do not request graph data
			return;
		}

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'penetrationsrate/getData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type HDSM.penetrationsRate.PenetrationsRateItemOTO */
				const data = result.data;

				if (result.success && data) {
					vm.set('storeRawData', data);

					me.fillStore();
					vm.getStore('uebersichtStore').setRootVisible(false);
				}
				view.setLoading(false);
			})
			.done();
	},

	/**
	 *
	 *
	 * @return {HDSM.penetrationsRate.PenetrationsRateItemOTO[]}
	 */
	fillStore: function () {
		const vm = this.getViewModel(),
			/** @type {HDSM.penetrationsRate.PenetrationsRateItemOTO[]} */
			data = Ext.clone(vm.get('storeRawData'));

		this.filterData(data);

		vm.getStore('uebersichtStore').setRoot({ children: data, expanded: true });

		return data;

	},

	/**
	 * @param {HDSM.penetrationsRate.PenetrationsRateItemOTO[]} data
	 */
	filterData: function (data) {

		if (Ext.isArray(data)) {
			for (let i = data.length - 1; i >= 0; i--) {
				this.filterData(data[i].children);
			}
		}

		return data;
	},


	treeColumnRender: function (value, metadata) {
		metadata.tdAttr = `data-qtip=""`;
		return value;
	},

	/**
	 *
	 * @param {String} value
	 * @param {Object} metadata
	 * @param {HDSM.penetrationsRate.PenetrationsRateItemOTO} record
	 * @return {*}
	 */
	dataColumnRenderer: function (value, metadata, record) {

		let data = record.isModel ? record.getData() : record,
			columnType = metadata.column.colType,
			selectedDate = this.getViewModel().get('selectedDate');
		return value
			? BC.utils.LinkUtils.generateLink(
				Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER),
				function () {
					/** @type {HDSM.penetrationsRate.PenetrationsRateFahrzeugeFilterITO} */
					const cellData = {
						columnType: columnType,
						idDistrikt: data.idDistrikt,
						idHaendler: data.idHaendler,
						idRegion: data.idRegion,
						nodeTyp: data.nodeTyp,
						statusDatum: selectedDate
					}

					HDSM.view.main.MainTabPanel.openTab({
						xtype: 'hdsmPenetrationsRateFahrzeugeTab',
						viewModel: {
							data: {
								cellData: cellData
							}
						}
					});
				}
			)
			: value;
	},


	onExportClick: function () {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = {
				date: vm.get('selectedDate')
			};

		const requestConfig = {};
		BC.utils.ResourceUtils.generateAndDownloadDocument({
			renderTo: view.getEl(),
			tContext: vm.get('tContext'),
			requestConfig:
				Ext.Object.merge({
					url: `penetrationsrate/readPenetrationsRateReport.json`,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					method: 'GET'
				}, requestConfig)
		}, true);
	}

});