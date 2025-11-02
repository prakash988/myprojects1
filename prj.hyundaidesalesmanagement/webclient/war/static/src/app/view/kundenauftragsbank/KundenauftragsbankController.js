Ext.define('HDSM.view.kundenauftragsbank.KundenauftragsbankController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmKundenauftragsbankController',

	requires: [
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'HDSM.EnumMetadata',
		'HDSM.i18n'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'Ext.util.Format',
		'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankItemOTOModel'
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
				url: 'kundenauftragsbank/getBasicInfo.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type HDSM.kundenauftragsbank.KundenauftragsbankBasicInfoOTO */
				const data = result.data;

				if (result.success && data) {
					vm.set('filterData', data);

					// let dateField to format maxDate
					const dateField = me.getView().lookupReference('dateField');
					dateField.setValue(data.maxDate);
					vm.set('selectedDate',  dateField.getValue());
				}
				view.setLoading(false);
			})
			.done();
	},

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			MONTH_COLUMN_INDEX = 5, // index for insert month columns
			params = {
				aDate: vm.get('selectedDate')
			};

		if (!view.down('bcFormPanel').isValid()) {
			// if filter form is not valid, do not request graph data
			return;
		}

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'kundenauftragsbank/getData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type HDSM.kundenauftragsbank.KundenauftragsbankOTO */
				const data = result.data;

				if (result.success && data && data.data && data.last3MonthsNames) {
					let treePanel = view.down('hdsmTreePanel'),
						headerContainer = treePanel.normalGrid.getHeaderContainer();

					if (JSON.stringify(vm.get('last3MonthsNames')) !== JSON.stringify(data.last3MonthsNames)) {
						// in case modelSetList has changed, we have to reconfigure it
						vm.set('last3MonthsNames', data.last3MonthsNames);
						headerContainer.remove(headerContainer.queryById(vm.get('monthColumnId')));

						if(vm.get('filterData.viewLastColumnsPermissionLevel') !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name)
							vm.set('monthColumnId', headerContainer.insert(MONTH_COLUMN_INDEX, me.createModellSetsColumn(data.last3MonthsNames)).getId());

						treePanel.reconfigure();
						treePanel.getView().refresh();
					}

					me.flattenModellSetWertValues(data.data);
					vm.set('storeRawData', data.data);

					me.fillStore();
					vm.getStore('uebersichtStore').setRootVisible(false);
				}
				view.setLoading(false);
			})
			.done();
	},

	/**
	 *
	 * @param  { Boolean? } setWerkFilter
	 * @return {HDSM.kundenauftragsbank.KundenauftragsbankItemOTO[]}
	 */
	fillStore: function (setWerkFilter) {
		const vm = this.getViewModel(),
			/** @type {HDSM.kundenauftragsbank.KundenauftragsbankItemOTO[]} */
			data = Ext.clone(vm.get('storeRawData'));
		//data = vm.get('storeRawData');

		setWerkFilter = setWerkFilter == null ? vm.get('setWerkFilter') : setWerkFilter;

		this.filterData(data, setWerkFilter);

		vm.getStore('uebersichtStore').setRoot({ children: data, expanded: true });
		return data;

	},

	/**
	 * @param {HDSM.kundenauftragsbank.KundenauftragsbankItemOTO[]} data
	 * @param {Boolean} setWerkFilter
	 */
	filterData: function (data, setWerkFilter) {
		//if !setWerkFilter => modelSetWerk == null

		if (Ext.isArray(data)) {
			for (let i = data.length - 1; i >= 0; i--) {
				const isVisible = setWerkFilter || (data[i].modellSetWerk == null) || (data[i].modellSetWerk == HDSM.EnumMetadata.kundenauftragsbank.ModellSetWerk.constants.SONSTIGE.name);

				if (!isVisible) {
					data.splice(i, 1);
				} else if (data[i].children) {
					this.filterData(data[i].children, setWerkFilter);
				}
			}
		}

		return data;
	},

	/**
	 **** @param {HDSM.retailforecast.ForecastModellSetOTO[]} last3MonthsNames
	 * @returns {Ext.Component|Object|Ext.Component[]|Object[]} modellSetColumns
	 */
	createModellSetsColumn: function (last3MonthsNames) {
		const getCol = function (config) {
			config.sortable = false;
			config.style = 'text-align: center; background:#f6f3f2; white-space:normal;';
			config.align = 'center';
			config.cls = 'hdsm-forecastingColumn hdsm-dynamicColumn';
			config.width = config.width || 70;
			return BC.utils.ClassicGridUtils.getColumnByType(config);
		};

		const monthColumns = [];

		for (let i = 0; i < last3MonthsNames.length; i++) {
			monthColumns.push(
				getCol({
					text: last3MonthsNames[i],
					metadata: {
						name: 'ezZielMonat' + (i + 1),
						dataType: 'Integer'
					}
				})
			)
		}

		return {
			text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_GRID_COLUMN_EZ_ZIEL,
			columns: monthColumns
		}
	},

	/**
	 * @param {HDSM.kundenauftragsbank.KundenauftragsbankItemOTO[]} data
	 */
	flattenModellSetWertValues: function (data) {
		for (let i = 0; i < data.length; i++) {
			if (data[i].modellSetWertValues) {
				for (let item in data[i].modellSetWertValues) {
					if (!Ext.isEmpty(item)) {
						data[i][item] = data[i].modellSetWertValues[item];
					}
				}
				delete data[i].modellSetWertValues;
			}
			if (data[i].children) {
				this.flattenModellSetWertValues(data[i].children);
			}
		}
	},

	treeColumnRender: function (value, metadata, record) {
		let data = record.data;
		metadata.tdAttr = `data-qtip=""`;
		if (data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name && data.tooltip) {
			metadata.tdAttr = `data-qtip="` + data.tooltip + `"`;
		}
		return value;
	},

	/**
	 *
	 * @param {String} value
	 * @param {Object} metadata
	 * @param {HDSM.kundenauftragsbank.KundenauftragsbankItemOTO} record
	 * @return {*}
	 */
	dataColumnRenderer: function (value, metadata, record) {
		let data = record.isModel ? record.getData() : record,
			columnTyp = metadata.column.colType,
			selectedDate = this.getViewModel().get('selectedDate');

		return value
			? BC.utils.LinkUtils.generateLink(
				Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER),
				function () {
					/** @type {HDSM.kundenauftragsbank.KundenauftragsbankFahrzeugeFilterITO} */
					const cellData = {
						idDistrikt: data.idDistrikt,
						idHaendler: data.idHaendler,
						idRegion: data.idRegion,
						modellSetWerk: data.modellSetWerk,
						idModellSet: data.idModellSet,
						nodeTyp: data.nodeTyp,
						statusDatum: selectedDate,
						columnTyp: columnTyp
					}
					HDSM.view.main.MainTabPanel.openTab({
						xtype: 'hdsmKundenauftragsbankFahrzeugeTab',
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

	onIconColumnRender: function (value, metaData, record) {
		/** @type {HDSM.kundenauftragsbank.KundenauftragsbankItemOTO} */
		const data = record.getData();
		let color = 'grey';
		switch (data.nodeTyp) {
			case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.GESAMT.name:
			case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.REGION.name:
			case HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.DISTRIKT.name:
				if (record.firstChild) {
					if (record.firstChild.data.visible) {
						color = 'green';
					}
					return '<span class="fa-stack" style="color:' + color + ';font-size:8px"><span class="fa fa-circle-o fa-stack-2x"><strong class="fa-stack-1x" style="font-size:10px;padding-top:3px">M</strong></span></span>';
				}
		}
		return '';
	},

	/**
	 *
	 * @param {HDSM.component.tree.TreePanel} treeView
	 * @param tdElement
	 * @param {number} rowIndex
	 * @param {number} colIndex
	 * @param {Event} event
	 * @param {HDSM.modelGen.retailforecast.ForecastItemOTOModel} record
	 */
	onIconColumnClick: function (treeView, tdElement, rowIndex, colIndex, event, record) {
		const me = this,
			view = me.getView(),
			nodeTyp = record.get(HDSM.modelGen.kundenauftragsbank.KundenauftragsbankItemOTOModel.metadata.nodeTyp.name);

		let spanWithColor = tdElement.getElementsByClassName('fa-stack'),
			childVisible = true;

		if (nodeTyp === HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.GESAMT.name ||
			nodeTyp === HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.REGION.name ||
			nodeTyp === HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.DISTRIKT.name) {

			view.setLoading(true);

			setTimeout(function () {
				Ext.suspendLayouts();
				try {
					record.eachChild((child) => {
						if (child.data.nodeTyp === HDSM.EnumMetadata.kundenauftragsbank.KundenauftragsbankNodeTyp.constants.GROUP_MODEL.name) {
							if (child.data.visible) {
								child.set('visible', false);
								childVisible = false;
							} else {
								child.set('visible', true);
							}
						}
					});

					if (childVisible) {
						spanWithColor[0].style.color = 'green';
					} else {
						spanWithColor[0].style.color = 'grey';
					}
				} finally {
					Ext.resumeLayouts(true);
					view.setLoading(false);
				}
			}, 50);
		}
	},

	onSetWerkFilter: function (checkbox, value) {
		this.fillStore(value);

	},

	onExportClick: function () {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = {
				date: vm.get('selectedDate'),
				isWithModelSetWerk: vm.get('setWerkFilter')
			};

		const requestConfig = {};
		BC.utils.ResourceUtils.generateAndDownloadDocument({
			renderTo: view.getEl(),
			tContext: vm.get('tContext'),
			requestConfig:
				Ext.Object.merge({
					url: `kundenauftragsbank/readKundenauftragsbankReport.json`,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					method: 'GET'
				}, requestConfig)
		}, true);
	}
});
