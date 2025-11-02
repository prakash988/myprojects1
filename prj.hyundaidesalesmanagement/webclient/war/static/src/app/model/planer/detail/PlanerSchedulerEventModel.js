/**
 * planer scheduler event model
 *
 * @author vladislav.kostka
 * @since 14.02.2019
 */
Ext.define('HDSM.model.planer.detail.PlanerSchedulerEventModel', {
	extend: 'BCSCH.model.BCSchedulerEventModel',

	requires: [
		'BC.utils.RecordUtils'
	],

	fields: BC.utils.RecordUtils.convertFieldsToRecord(BC.ToMetadata.scheduler.EventOTO.fields),

	onEventCreated: function () {
		if (this.getTooltipFields) {
			this.set('TipTextForTpl', this.get('color'));
			const sd = this.get('startDate');
			const fd = this.getTooltipDateFormat();
			this.set('TipStartDateForTpl', Ext.Date.format(this.get('startDate'), 'j. M. Y'));
			this.set('TipEndDateForTpl', Ext.Date.format(this.get('endDate'),'j. M. Y'));
		}
	}
});