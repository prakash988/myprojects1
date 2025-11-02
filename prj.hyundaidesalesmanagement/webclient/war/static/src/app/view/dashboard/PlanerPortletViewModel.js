/**
 * Planer Portlet viewModel
 *
 * @author Vladislav Kostka
 * @since 05-02-2019
 */
Ext.define('HDSM.view.dashboard.PlanerPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmPlanerPortletViewModel',
	requires: [
		'Ext.data.proxy.Memory',
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'HDSM.i18n',
		'HDSM.modelGen.haendler.HaendlerShortInfoOTOModel',
		'HDSM.utils.SchedulerHelper'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	constructor: function (cfg) {
		const me = this;
		me.callParent([cfg]);

		const planerType = me.get('planerType');
		const urlPrefix = HDSM.utils.SchedulerHelper.getPlanerUrlPrefix(planerType);
		if (urlPrefix) {
			me.set('planerName', urlPrefix);
		}
	},

	stores: {
		haendlerAkteStore: {
			type: 'bcStore',
			tContext: '{tContext}',
			url: 'haendler/readHaendlerList.json',
			model: 'HDSM.modelGen.haendler.HaendlerShortInfoOTOModel'
		},
		modelSetStore: {
			type: 'bcStore',
			proxy: 'memory',
			listeners: {
				datachanged: 'onModelSetDataChanged'
			}
		},
	},

	formulas: {
		benutzerPlanerRecht: function (get) {
			// value is returned in descendant
			return null;
		},

		cartesianCaptions: {
			bind: '{calculationDate}',
			get: function (date) {
				return `${HDSM.i18n.text.ERFULLUNG_NACH_MODELL} ${HDSM.i18n.text.ZUM} ${BC.utils.DateUtils.formatDate(date, HDSM.utils.SchedulerHelper.displayDateFormatNumeric)}:`;
			}
		},

		chartMaximumMinimum: {
			bind: '{portletData}',
			get: (portletData) => {
				let currentMinimum = null,
					currentMaximum = null,
					messageCurrentMaximum = null,
					newMaxMin = {};
				// 10% of the screen reserved for the label
				const labelReserve = 0.1,
					// 60% of the screen reserved for the label 40% value width => 60/40 => 1.5
					messageLabelReserve = 1.5;
				if (portletData && portletData.resources) {
					/** @type {HDSM.planer.PlanerPortletModellSetDetailOTO[]} */
					const resources = portletData.resources;
					for (let idx = 0; idx < resources.length; idx++) {
						if (resources[idx].shortWarningMessageAboutCarsToBeReplaced) {
							if (messageCurrentMaximum === null ||
								resources[idx].count > messageCurrentMaximum) {
								messageCurrentMaximum = resources[idx].count;
							}
						}
						if (currentMaximum === null || resources[idx].count > currentMaximum) {
							currentMaximum = resources[idx].count;
						}
						if (currentMinimum === null || resources[idx].count < currentMinimum) {
							currentMinimum = resources[idx].count;
						}
					}
				}

				let newMax = 0;
				let newMin = 0;

				// Calculating reserve for the label on left side of graph
				if (currentMinimum < 0) {
					newMin = Math.floor(currentMaximum - (currentMaximum - currentMinimum) / (1 - labelReserve));
				}

				// Calculating reserve for the label on right side of graph
				if (currentMaximum > 0) {
					newMax = Math.ceil(currentMinimum + (currentMaximum - currentMinimum) / (1 - labelReserve));
				}

				// if there is some message in label than recalculate maximum of graph
				if (messageCurrentMaximum && currentMaximum * 0.4 < messageCurrentMaximum) {
					newMax = messageCurrentMaximum + Math.ceil(currentMaximum * messageLabelReserve) - newMin;
				}

				if (messageCurrentMaximum !== null && Math.abs(newMin) === newMax) {
					newMax++;
				}

				newMaxMin.minimum = newMin;
				newMaxMin.maximum = newMax;

				return newMaxMin;
			}
		}
	},

	data: {
		haendlerComboBoxBehavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		haendlerDetailsBehavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		portletDataBehavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		zuDenDetailsBehavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		portletDataMessageBehavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
		planerName: null,
		planerType: null,
		portletData: undefined,
		portletDataMessage: null,
		portletIconCls: null,
		selectedIdHaendler: null,
		calculationDate: null,
		inKarenzzeitSafeZone: 10
	}
});