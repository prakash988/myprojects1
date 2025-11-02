/**
 * Retail Forecasting Portlet controller
 *
 * @author rulda
 * @since cca 1-Jan-2021
 */
Ext.define('HDSM.view.dashboard.RetailForecastingPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmRetailForecastingPortletController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
	],

	checkImage: Image,
	dblCheckImage: Image,

	init: function () {
		this.dblCheckImage = new Image();
		//svg can handle only Chrome
		this.dblCheckImage.src = "data:image/svg+png;base64, iVBORw0KGgoAAAANSUhEUgAAABgAAAAYCAYAAADgdz34AAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAADsMAAA7DAcdvqGQAAAGwSURBVEhLpZTNLgRBFIXvEKysvYKVSEQmdCZsWZF4AivBvEM/gJ2w8waCtdVMJsL4SfAWwgOIn+GcvlW6u6qnu2t8yal7q7r63KmfafkXsexAA+jcjHg0TAyH5iLHkPW4wNimyf8YNzEM35zMyqpMS0cuTT9hzMT6FJuTH+hJ05TiFcRygF8zg1/zbEaUcvN9PD/RbopfQA9sG9pAkRcUuTfjVeZ85pGfHMsZ2uxB8eVdTWuYxzKH9gbi1q+g33cLfKN1z4UmpI75LTSV9EU+oZZr1oasoYXGoeZkAurmz6Ajd9j3V2TrkGtqoXm7wtzy5R9yeRFrfpT0ys0/oKj4mmqRN2RrkC0Sar6MOQ/6cixNtF1oAPHBI4cR99AeJvkI5uw0kNC8B/FQCCc0MW6LbJl4amJtc8IC74ju5HwRS7k5r+VS1pzwmrrXkkxCfUye1y4YwZxwBQuI15DdoixcyaKm4ebEHjJNrqBhRbjKYHOS3vPylRRRaU7ST4VOjCC+WEUtc+L+U6u2i9Q2J34BMrxIkDlxv6ZKjE+Fv13MoxBzUrwCi66kpx1pmcIBiPwCQRyWNETVokwAAAAASUVORK5CYII=";

		this.checkImage = new Image();
		this.checkImage.src = "data:image/svg+png;base64, iVBORw0KGgoAAAANSUhEUgAAABgAAAAYCAYAAADgdz34AAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAADsMAAA7DAcdvqGQAAADsSURBVEhL7ZMxDoIwGIV/vICzHkCP4KyLqzEeiAOZ6GaYnD0Ci6POhgv4Hn8b05TSFhn5kgf8BL8XW5CJGIU5j0MpcxzPyBI5Yq7HK1B5hWzaWeSF7MYp8OWW58xcDCcsJ81//6BfXiPb4QUJcjzz1oJSVjheEG7MCfOHt4MkyjkURn5H+GqRB7IPlmTICTf5hlg54Q8rI3LJlBMWNHrp4JcMkBMu0QJnLtG6veOiy6Vky4nd5FgJyZaT32vaX9JFVE7c7yC9JElO/A8tXpIsJ34BCZdkyUl3AfFLsuUkXEC05KqDHHLlEwmIfAFeLE/nhKAlzAAAAABJRU5ErkJggg==";

		const me = this,
			vm = this.getViewModel();
		vm.bind('{combos}', function (combos) {
			this.loadChartData();
		}, this, { deep: true });

		vm.bind('{combos.currentStichtageId}', function () {
				me.createLinkPortlet();
				const store = me.getViewModel().getStore('distriktStore');
				if (store) {
					store.load();
					store.loadData([]);
				}
			}
		);
	},

	// one bar (the bottom one) of the chart has always missing line before label after first render. This is workaround => force to make another render
	resetChartData: function () {
		const me = this,
			vm = this.getViewModel(),
			chartStore = vm.get('chartStore'),
			data = vm.get('chartData');

		if (data) {
			setTimeout(function () {
				chartStore.setData(data);
				vm.set('chartData', data);
				vm.notify();
			}, 100);
		}
	},

	onRefresh: function () {
		this.createLinkPortlet();
		const me = this;
		this.onLoadBasicInfoPortlet(function () {
			me.loadChartData(true)
		});
	},

	onLoadBasicInfoPortlet: function (callback) {
		const view = this.getView();
		const vm = this.getViewModel();

		view.setLoading(true);


		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/getBasicInfo.json',
				tContext: vm.get('tContext'),
				callback: callback
			})
			.then(function (result) {
				/** @type HDSM.retailforecast.PortletForecastBasicInfoOTO */
				const data = result.data;

				if (result.success && data) {

					const defaultValue = {
						currentStichtage: data.stichtag,
						currentGeoType: data.geoType,
						currentRegion: data.region,
						currentDistrict: data.distrikt
					};

					if (data.stichtag) {
						vm.set('preselectedYear', data.stichtag.jahr);
					}
					;

					vm.set('combos', defaultValue);
					vm.set('hideControls', data.stichtag == null);
					;
				}
			})
			.always(view.setLoading.bind(view, false))
			.done();
	},

	getRequestParam: function () {
		const vm = this.getViewModel(),
			combos = vm.get('combos');

		/** @type HDSM.retailforecast.PortletForecastGraphParamsITO */
		const params = {};

		params.idRFStichtag = combos.currentStichtageId;
		params.geoTyp = combos.currentGeoType != null ? combos.currentGeoType.id : null;
		params.idDistrikt = params.geoTyp === 'DISTRIKT' ? combos.currentDistrictId : null;
		params.idRegion = (params.geoTyp === 'REGION' && combos.currentRegion != null) ? combos.currentRegion.id : null;

		return params;
	},


	isValidParams: function (params) {
		return params.idRFStichtag != null && params.geoTyp != null
			&&
			(params.geoTyp === 'HAENDLERNETZ_GESAMT'
				||
				(params.geoTyp === 'REGION' && params.idRegion != null)
				||
				(params.geoTyp === 'DISTRIKT' && params.idDistrikt != null)
			);
	},

	loadChartData: function (force) {
		const vm = this.getViewModel(),
			view = this.getView(),
			me = this;

		const params = this.getRequestParam(),
			lastParams = vm.get('lastParams');

		//console.log("loadChartData", this.isValidParams(params), JSON.stringify(lastParams) === JSON.stringify(params), params, vm.get('combos'));
		if (!this.isValidParams(params) ||
			(!force && JSON.stringify(lastParams) === JSON.stringify(params))) {
			return
		}

		vm.set('lastParams', params);
		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/getGraphBarData.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type HDSM.retailforecast.PortletGraphBarItemOTO[] */
				const data = result.data;

				if (result.success && Ext.isArray(data)) {
					const mapped = data.map(item => {
						item.ziel = item.ziel || 0;
						item.forecast = item.forecast || 0;

						if (item.ziel > item.forecast) {
							item.base = item.forecast;
							item.over = item.ziel - item.forecast;
							item.miss = 0;
						} else {
							item.base = item.ziel;
							item.over = 0;
							item.miss = item.forecast - item.ziel;
						}
						return item;
					}).reverse();

					const chartStore = vm.get('chartStore');
					chartStore.removeAll();
					chartStore.setData(mapped);
					vm.set('chartData', mapped);


					//becouse of graphic issue of chart during first render - render it again
					if (vm.get('firstRender')) {
						vm.notify();
						vm.set('firstRender', false);
						me.resetChartData();
					}
				}
			})
			.always(function () {
				view.setLoading(false);
			})
			.done();
	},

	onButtonClick: function () {
		this.openTabFromLink()();
	},

	openTabFromLink: function () {
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		let tab;
		let retailForecastingRight = BC.Benutzer.rights.BCnRetailForecastUebersichRecht;
		if (retailForecastingRight) {
			if (retailForecastingRight.BROWSE.permissionLevel === permissionEnabled) {
				// browse tab
				const xtypeBrowse = this.getView().getRetailForecastingBrowseTabConfig().xtype,
					vm = this.getViewModel(),
					combos = vm.get('combos'),
					filters = {
						idRFStichtag: combos.currentStichtageId,
						year: vm.get('preselectedYear'),
						idDistrikt: combos.currentDistrictId
					};

				tab = function () {
					HDSM.view.main.MainTabPanel.openTab({
						xtype: xtypeBrowse,
						//isSingleInstance: true,
						preselectedFilters: filters,
					});
				}
			}
		}
		return tab;
	},

	onChartRender: function (chart) {
		const vm = this.getViewModel();
		vm.bind('{chartMaximumMinimum}', function (maximum) {
			// it also fixes issue with wrong chart redraw (tick labels on wrong place)

			if (chart.getAxes()[0].getMaximum !== maximum) {
				chart.getAxes()[0].setMaximum(maximum || NaN);
				chart.redraw();
			}
		});
	}
	,

	onIconRender: function (axis, label, layoutContext/*, lastLabel*/) {
		const id = axis.getChart().id + '-' + axis.id,
			canvas = document.getElementById(id).querySelector('canvas');
		let tooltip;

		if (Array.isArray(layoutContext.data)) {
			const index = layoutContext.data.indexOf(label);
			if (index >= 0) {
				const matrix = layoutContext.attr.matrix,
					yy = matrix.getYY(),
					dy = matrix.getDY(),
					y = index * yy + dy,
					itemSize = Math.min(Math.floor(-yy * .7), 24),
					recordRaw = this.getViewModel().getStore('chartStore').findRecord('title', label, 0, false, false, true),
					record = recordRaw == null ? {} : recordRaw.data;
				tooltip = record.checkmarkTooltip;

				const ctx = canvas.getContext('2d');
				switch (record.checkmark) {
					case "SINGLE" :
						ctx.drawImage(this.checkImage, 3, Math.floor(y - itemSize / 2), itemSize, itemSize);
						break;
					case "DOUBLE":
						ctx.drawImage(this.dblCheckImage, 3, Math.floor(y - itemSize / 2), itemSize, itemSize)
						break;
					default:
						tooltip = undefined;
						break;
				}
			}
		}

		document.getElementById(id).style.cssText += ';z-index: 50 !important;';

		return {
			value: '       ',  //ensure width column for icon
			canvas: canvas,
			tooltip: tooltip
		}
	},
	onChartDataChanged: function () {
		const v = this.getView();
		const chart = v.lookupReference('portletChart');
		if (chart) {
			chart.redraw();
		}
	},

	/**
	 * Create link for portlet
	 */
	createLinkPortlet: function () {
		const field = this.lookupReference('sensitiveLink');
		field.setHtml(
			BC.utils.LinkUtils.generateLink(
				HDSM.i18n.text.ZU_DEN_DETAIL,
				this.openTabFromLink()
			));
	}
});
