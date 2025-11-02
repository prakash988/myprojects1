/**
 * planer detail body viewmodel
 *
 * @author Ladislav Solana
 * @since 06-Feb-19
 * @abstract
 */

Ext.define('HDSM.view.planer.detail.PlanerDetailBodyViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmPlanerDetailBodyViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.DateUtils',
		'HDSM.view.planer.detail.PlanerSchedulerData'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'HDSM.model.planer.detail.PlanerSchedulerEventModel',
		'HDSM.model.planer.detail.PlanerSchedulerResourceModel',
		'HDSM.utils.SchedulerHelper',
		'Sch.data.EventStore',
		'Sch.data.ResourceStore'
	],

	stores: {
		schedulerResourceStore: {
			type: 'resourcestore',
			model: 'HDSM.model.planer.detail.PlanerSchedulerResourceModel'
		},
		schedulerEventStore: {
			type: 'eventstore',
			model: 'HDSM.model.planer.detail.PlanerSchedulerEventModel'
		},
		schedulerResourceStore2: {
			type: 'resourcestore',
			model: 'HDSM.model.planer.detail.PlanerSchedulerResourceModel'
		},
		schedulerEventStore2: {
			type: 'eventstore',
			model: 'HDSM.model.planer.detail.PlanerSchedulerEventModel'
		}
	},

	getSchData: function () {
		if (!this.get('schData')) {
			this.set('schData', Ext.create('HDSM.view.planer.detail.PlanerSchedulerData', { eventColors: this.get('eventColors') }));
		}
		return this.get('schData');
	},

	formulas: {
		hasPlanerData: {
			bind: '{schedulerData}',
			get: (schedulerData) => {
				return !!schedulerData;
			}
		},
		planerDataBehavior: {
			bind: '{hasPlanerData}',
			get: (hasPlanerData) => {
				let permissionLevel;
				if (hasPlanerData) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
				} else {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				}
				return permissionLevel;
			}
		},
		planerDataMessageBehavior: {
			bind: '{schedulerDataMessage}',
			get: (schedulerDataMessage) => {
				let permissionLevel;
				if (schedulerDataMessage) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
				} else {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				}
				return permissionLevel;
			}
		},
		dateAnzahlText: {
			bind: '{timeLines}',
			get: (timeLines) => {
				let text = '';
				if (timeLines && timeLines.length > 0) {
					text = BC.utils.DateUtils.formatDate(timeLines[0].date, HDSM.utils.SchedulerHelper.displayDateFormatNumeric);
				}
				return text;
			}
		},
		gesamtHeight: {
			bind: {
				year: '{jahr}',
				subTabIndex: '{subTabIndex}'
			},
			get: function (data) {
				// heights
				const uebersicht2019 = 149,
					uebersicht2020Plus = 106,
					others = 76;

				return data.subTabIndex === 0 ? data.year === 2019 ? uebersicht2019 : uebersicht2020Plus : others;
			}
		}
	},

	data: {
		schedulerData: null,
		schedulerDataMessage: null,
		schData: null,
		timeLines: null,
		subTabIndex: 0,
		// keep synchronized with width of mindAnzahlMind column in view
		anzahlColumnWidthMind: 60,
		// keep synchronized with width of mindAnzahlDate column in view
		anzahlColumnWidthDate: 80
	}
});