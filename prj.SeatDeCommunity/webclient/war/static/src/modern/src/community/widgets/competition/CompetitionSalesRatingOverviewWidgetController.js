/**
 * CompetitionSalesRatingOverviewWidgetController
 *
 * @author Sreeraj Rajappan
 * @since 11-01-2019
 */
Ext.define('SDSC.community.widgets.competition.CompetitionSalesRatingOverviewWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscCompetitionSalesRatingOverviewWidgetController',

	requires: [
		'BC.utils.RequestUtils',
		'SDSC.i18n',
		'SDSC.modelGen.sales.SalesRatingOverviewItemOTOModel'
	],

	onRefresh: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			salesOverviewChart = v.lookupReference('salesOverviewChart'),
			salesRatingFilterTypeCombo = v.lookupReference('salesRatingFilterTypeCombo'),
			saleRatingCarBrandFilterCombo = v.lookupReference('saleRatingCarBrandFilterCombo'),
			params = {},
			competitionId = v.getWidgetContextData().competitionId,
			selectedDistrictId = Ext.isObject(vm.get('salesRatingOverviewData.selectedDistrict')) ? vm.get('salesRatingOverviewData.selectedDistrict').id : vm.get('salesRatingOverviewData.selectedDistrict'),
			selectedRegionId = Ext.isObject(vm.get('salesRatingOverviewData.selectedRegion')) ? vm.get('salesRatingOverviewData.selectedRegion').id : vm.get('salesRatingOverviewData.selectedRegion'),
			selectedSalesmanGroupDefinitionId = Ext.isObject(vm.get('salesRatingOverviewData.selectedSalesmanGroupDefinition')) ? vm.get('salesRatingOverviewData.selectedSalesmanGroupDefinition').id : vm.get('salesRatingOverviewData.selectedSalesmanGroupDefinition'),

			/** @type {SDSC.sales.SalesRatingOverviewContextDataOTO } */
			widgetContextData = v.getWidgetContextData(),
			urlPrefix = (widgetContextData.onlyEvaluatedSales)
				? 'competition'
				: 'salesRegistration';

		vm.set('competitionId', competitionId);
		if (widgetContextData.onlyEvaluatedSales) {
			v.setTitle(widgetContextData.competitionName + ' > ' + SDSC.i18n.text.MEINE_VERKAUFSENTWICKLUNG1);
			vm.set('salesCompetitionSubTitle', SDSC.i18n.text.ENTWICKLUNG_DER_VERKAUFE_UBER_DIE_MONATE);
		} else {
			v.setTitle(SDSC.i18n.text.MEINE_VERKAUFSENTWICKLUNG1);
			vm.set('salesCompetitionSubTitle', SDSC.i18n.text.VERKAUFSENTWICKLUNG_ALLER_IM_CLUB_GEMELDETEN_FAHRZEUGE);
		}

		params.competitionId = competitionId;
		params.salesmanGroupDefinitionId = selectedSalesmanGroupDefinitionId;
		params.districtId = selectedDistrictId;
		params.regionId = selectedRegionId;
		params.salesRatingType = vm.get('salesRatingType');
		params.salesRatingFilterType = vm.get('salesRatingFilterType');
		params.saleRatingCarBrandFilter = vm.get('saleRatingCarBrandFilter');

		BC.utils.RequestUtils
			.ajax({
				url: urlPrefix + '/readCompetitionSalesRatingOverview.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type {SDSC.sales.SalesRatingOverviewOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					vm.set('salesRatingOverviewData', data);
					salesRatingFilterTypeCombo.setValue(Ext.isObject(data.salesRatingFilterType) ? data.salesRatingFilterType.id : data.salesRatingFilterType);
					salesRatingFilterTypeCombo.getStore().reload(); //required here, otherwise value is not updating in combobox
					salesRatingFilterTypeCombo.validate();

					saleRatingCarBrandFilterCombo.setValue(Ext.isObject(data.saleRatingCarBrandFilter) ? data.saleRatingCarBrandFilter.id : data.saleRatingCarBrandFilter);
					saleRatingCarBrandFilterCombo.getStore().reload(); //required here, otherwise value is not updating in combobox
					saleRatingCarBrandFilterCombo.validate();

					salesOverviewChart.getStore().loadRawData(data.overviewItemList);

					var salesRatingType = Ext.isObject(data.salesRatingType) ? data.salesRatingType.id : data.salesRatingType;
					if (salesRatingType === SDSC.EnumMetadata.sales.SalesRatingType.constants.DEVELOPMENT.name) {
						vm.set('salesRatingTypeDevelopment', true);
					} else {
						vm.set('salesRatingTypeDevelopment', false);
					}
					vm.set('salesRatingType', Ext.isObject(data.salesRatingType) ? data.salesRatingType.id : data.salesRatingType);
					vm.notify();
					//workaround fix for a bug, where chart did not properly render
					if(salesOverviewChart.element.component.lastSize.height === undefined){
						salesOverviewChart.setWidth(salesOverviewChart.up().element.getWidth() - 40);
					}else{
						salesOverviewChart.setWidth(null);
					}
				}
			})
			.done();
	},
	onSalesRatingFilterTypeChange: function (c) {
		var me = this;

		me.onResetFilters();
	},
	onResetFilters: function () {
		var me = this,
			v = me.getView(),
			salesmanGroupCombo = v.lookupReference('salesmanGroupCombo'),
			districtListCombo = v.lookupReference('districtListCombo'),
			regionListCombo = v.lookupReference('regionListCombo');

		salesmanGroupCombo.reset();
		districtListCombo.reset();
		regionListCombo.reset();

		salesmanGroupCombo.validate();
		districtListCombo.validate();
		regionListCombo.validate();
	},

	onBarTipRender: function (tooltip, record, item) {
		var field = item.field,
			metaData = SDSC.modelGen.sales.SalesRatingOverviewItemOTOModel.metadata, text;
		if (field === metaData.comparedSaleCount.name) {
			text = record.get(metaData.comparedSaleCount.name);
		} else {
			text = record.get(metaData.currentSaleCount.name);
		}

		tooltip.setHtml(text);
	},

	onSalesRatingTypeCheck: function (c) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			val = c.getValue();

		vm.set('salesRatingType', val);
		if (v.lookupReference('salesRatingFilterFormPanel').validate()) {
			me.onRefresh();
		}
	},

	resetFilter: function () {
		var me = this,
			v = me.getView(),
			salesRatingFilterTypeCombo = v.lookupReference('salesRatingFilterTypeCombo');

		salesRatingFilterTypeCombo.reset();
		salesRatingFilterTypeCombo.validate();

		me.onResetFilters();
	},

	applyFilter: function () {
		this.onRefresh();
	}
});
