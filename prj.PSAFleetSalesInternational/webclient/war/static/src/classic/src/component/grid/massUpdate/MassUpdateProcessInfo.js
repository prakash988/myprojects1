/**
 * MassUpdate ProcessInfo spinner component with tooltip
 *
 * @author ilja.meleskevic
 * @since 04/06/2024
 */
Ext.define('PSAFS.component.grid.massUpdate.MassUpdateProcessInfo', {
	extend: 'Ext.Component',
	alias: 'widget.psafsMassUpdateProcessInfo',

	requires: [
		'Ext.tip.ToolTip',
		'Ext.util.TaskRunner',
		'PSAFS.i18n'
	],

	config: {
		/**
		 * The "process info" data that will be shown/rendered
		 * @cfg {PSAFS.protocol.massoperation.ProtocolMassOperationProcessInfoOTO} processInfo
		 */
		processInfo: null,


		/**
		 *  @cfg {String} protocolMassOperationId - ID of the protocol Mass Operation
		 */
		protocolMassOperationId: null,

		/**
		 * @cfg {number | null} define a size of this component - "cog well" font awesome symbol
		 */
		fontSize: null,

		/**
		 * @cfg {number} statusInterval - a number of milliseconds to repeat query to the server for a new "process info" state
		 */
		statusInterval: 20000,

		/**
		 * @cfg {String} tContext for the ajax requests
		 */
		tContext: null
	},

	/**
	 * @private
	 */
	protocolMassOperationId: null,
	tooltip: null,
	initialized: false,

	/**
	 * @property {Ext.util.TaskRunner.Task} task that repeatedly asks for a new "process info"
	 * @private
	 */
	task: null,

	// initComponent: function () {
	// 	this.protocolMassOperationId = this.lookupViewModel().get('protocolMassOperationId');
	// 	this.callParent(arguments);
	// },

	updateProcessInfo: function (processInfo, oldProcessInfo) {
		const me = this,
			fontSize = this.getFontSize();

		let icon = null,
			iconClass = null,
			tooltipText = null;

		if (Ext.isEmpty(processInfo)) {
			me.hide();
			this.initialized = false;
		} else {

			if (processInfo.processType) {
				icon = '<i style="font-size: ' + fontSize + ';"></i>';
				iconClass = 'psafs-massUpdate-processInfo-processRunning';
				tooltipText = this.getTooltipText(processInfo);

				if (this.initialized === false) {
					me.processHtml(icon, iconClass, tooltipText);
					me.checkProtocolMassOperationProcessInfoState();
				}

			} else {
				me.hide()
				this.initialized = false;
			}
		}

	},

	/**
	 *
	 * @param icon
	 * @param {String} iconClass
	 * @param {String} tooltipText
	 */
	processHtml: function (icon, iconClass, tooltipText) {
		const el = this.getEl();
		if (el) {
			el.dom.innerHTML = icon;

			const iconEl = el.down('i');

			if (iconEl) {
				iconEl.addCls(iconClass);
				iconClass === 'psafs-massUpdate-processInfo-processRunning'
					? iconEl.on('click', this.readProtocolMassOperationProcessInfo, this)
					: iconEl.un('click', this.readProtocolMassOperationProcessInfo, this);

				this.tooltip = Ext.create('Ext.tip.ToolTip', {
					target: iconEl,
					html: tooltipText
				});
				this.initialized = true;
				this.show();

			} else {
				this.initialized = false;
				this.hide();
			}
		}

	},

	getTooltipText: function (processInfo) {
		return Ext.String.format(
			PSAFS.i18n.text.component.grid.massUpdate.MassUpdateProcessInfo.tooltip.processRunning.TEXT,
			processInfo.processType.text,
			processInfo.inProcessDescriptorCount,
			processInfo.totalDescriptorCount
		);
	},

	processInfoWarning: function () {
		const icon = '<i style="font-size: ' + this.getFontSize() + ';"></i>',
			iconClass = 'psafs-massUpdate-processInfo-infoWarning',
			tooltipText = PSAFS.i18n.text.component.grid.massUpdate.MassUpdateProcessInfo.tooltip.noProcess.TEXT;
		this.processHtml(icon, iconClass, tooltipText);
	},

	/**
	 * @private
	 */
	readProtocolMassOperationProcessInfo: function () {
		const me = this;

		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/readProtocolMassOperationProcessInfo.json',
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolMassOperationId: me.protocolMassOperationId
				}),
				tContext: me.getTContext()
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.massoperation.ProtocolMassOperationProcessInfoOTO} */
				const processInfo = result.data;

				if (result.success && processInfo) {
					if (Ext.isEmpty(processInfo.processType)) {
						me.processInfoWarning();
					}
				}
			}).done()
	},

	checkProtocolMassOperationProcessInfoState: function () {
		const me = this,
			statusInterval = me.getStatusInterval(),
			runner = new Ext.util.TaskRunner();

		me.task = runner.newTask({
			run: function () {
				BC.utils.RequestUtils
					.ajax({
						url: 'massOperation/readProtocolMassOperationProcessInfo.json',
						params: BC.utils.RequestUtils.encodeRequestParams({
							protocolMassOperationId: me.protocolMassOperationId
						}),
						tContext: me.getTContext()
					})
					.then(function (result) {
						/** @type {PSAFS.protocol.massoperation.ProtocolMassOperationProcessInfoOTO} */
						const processInfo = result.data;

						if (result.success && processInfo) {
							if (Ext.isEmpty(processInfo.processType)) {
								me.processInfoWarning();
								me.task.stop();
							} else {
								me.tooltip = Ext.create('Ext.tip.ToolTip', {
									target: me.getEl().down('i'),
									html: me.getTooltipText(processInfo)
								});
							}
						}
						if (!result.success) {
							me.task.stop();
						}
					})

			},
			interval: statusInterval
		});
		me.task.start();
	},

	destroy: function () {
		if (this.task) {
			this.task.stop(true);
		}
	}
});