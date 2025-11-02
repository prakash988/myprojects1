/**
 * planer scheduler data
 *
 * @author Ladislav Solana
 * @since 06-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerSchedulerData', {
	extend: 'BCSCH.SchedulerData',

	requires: [
		'HDSM.EnumMetadata',
		'HDSM.modelGen.planer.detail.PlanerResourceOTOModel',
		'HDSM.modelGen.planer.detail.PlanerSubTabDataOTOModel'
	],

	config: {
		eventColors: undefined
	},

	schedulerDataOTO: HDSM.modelGen.planer.detail.PlanerSubTabDataOTOModel,

	resourceOTO: HDSM.modelGen.planer.detail.PlanerResourceOTOModel,
	resourceModel: 'HDSM.model.planer.detail.PlanerSchedulerResourceModel',

	eventOTO: BC.ToMetadata.scheduler.EventOTO,
	eventModel: 'HDSM.model.planer.detail.PlanerSchedulerEventModel',
	eventStyle: 'border',

	constructor: function (config) {
		this.initConfig(config);
	},

	/**
	 *
	 * @param {HDSM.planer.detail.PlanerSubTabDataOTO[]} schedulerData from server
	 */
	setSchedulerData: function (schedulerData) {
		this.callParent(arguments);
	},

	/**
	 * @param {HDSM.model.planer.detail.PlanerSchedulerResourceModel} resourceRec  - resource record
	 * @param {HDSM.planer.detail.PlanerResourceOTO} resourceTO - resource data - TO from server
	 * @param {Number} schedulerIndex
	 */
	onResourceCreated: function (resourceRec, resourceTO, schedulerIndex) {
		if (resourceTO.isStichtagsmessung) {
			resourceRec.set('Cls', 'stichtag-messung-resource');
		}
		if (resourceTO.isAktuelleMessungGesamt) {
			resourceRec.set('Cls', 'aktuelle-messung-resource');
		}
		if (resourceTO.isRichtlinie) {
			resourceRec.set('Cls', 'lw-richtlinie-resource');
		}
		resourceRec.commit(true);
	},

	/**
	 * @param {HDSM.model.planer.detail.PlanerSchedulerEventModel} eventRec
	 * @param {HDSM.model.planer.detail.PlanerSchedulerResourceModel} resourceRec
	 * @param {Object} event {@link BC.ToMetadata.scheduler.EventOTO}
	 * @param {HDSM.planer.detail.PlanerResourceOTO} resource
	 * @param {number} schedulerIndex
	 */
	onEventCreated: function (eventRec, resourceRec, event, resource, schedulerIndex) {
		const eventColors = this.getEventColors();
		const colorValue = eventColors[event.color] ? eventColors[event.color].value : '';
		const cmItem = this.getColorMapper()[event.color];

		if (cmItem) {
			let bgCls = cmItem.bgCls;
			if (resource.isStichtagsmessung) {
				if (event.color === HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_RED.name) {
					bgCls = 'stichtag-event-cross';
					eventRec.set('EventIconWidth', 24);
				} else if (event.color === HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_GREEN.name ||
					event.color === HDSM.EnumMetadata.planer.PlanerEventColor.constants.ORANGE.name) {
					bgCls = 'stichtag-event-check';
					eventRec.set('EventIconWidth', 24);
				}
			} else {
				if (event.color === HDSM.EnumMetadata.planer.PlanerEventColor.constants.DARK_RED.name) {
					eventRec.set('EventIconWidth', 20); // class 'vfw-event-red': warning-icon has width 20px
				}
			}

			eventRec.set('TipTextForTpl', cmItem ? cmItem.getDescription(resource, event, schedulerIndex) : undefined);
			eventRec.set('BgColor', cmItem ? colorValue : undefined);
			eventRec.set('BgCls', cmItem ? bgCls : undefined);

			eventRec.commit(true);
		}
	}
});
