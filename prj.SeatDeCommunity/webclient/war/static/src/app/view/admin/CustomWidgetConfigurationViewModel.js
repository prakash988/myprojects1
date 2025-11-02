/**
 * Custom Widget Configuration View Model
 *
 * @author Divya Sharma
 * @since 16-08-2017
 */
Ext.define('SDSC.view.admin.CustomWidgetConfigurationViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscCustomWidgetConfigurationViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDSC.EnumMetadata',
		'SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel'
	],

	formulas: {
		fieldDisabled: function (get) {
			var widgetMode = get('widgetMode');
			return widgetMode === BC.utils.BehaviorUtils.modes.edit
		},
		linkFieldHidden: {
			bind: '{widgetData.' + SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.linkEnabled.name + '}',
			get: function (linkEnabled) {
				return linkEnabled !== true;
			}
		},
		linkFieldDisabled: {
			bind: {
				mode: '{widgetMode}',
				linkEnabled: '{widgetData.' + SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.linkEnabled.name + '}'
			},
			get: function (data) {
				var widgetMode = data.mode,
					linkEnabled = data.linkEnabled;

				return widgetMode !== BC.utils.BehaviorUtils.modes.edit || linkEnabled !== true;
			}
		},
		competitionComboHidden: {
			bind: '{widgetData.' + SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata.linkType.name + '}',
			get: function (linkType) {
				var type = Ext.isObject(linkType) ? linkType.id : linkType;
				return SDSC.EnumMetadata.admin.CustomWidgetLinkType.constants.SLOT_MACHINE.name !== type;
			}
		}
	},

	stores: {
		competitionStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readAvailableCustomWidgetCompetitionList.json'
		}
	},

	data: {
		imageFile: null,
		widgetData: null,
		widgetMode: BC.utils.BehaviorUtils.modes.view,
		customWidgetConfiguration: null,
		imageChanged: false,
		widgetPosition: null,
		imgHeight: null
	}
});