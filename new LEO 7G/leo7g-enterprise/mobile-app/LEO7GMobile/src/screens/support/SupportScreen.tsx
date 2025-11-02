import React, { useState } from 'react';
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  RefreshControl,
  Alert,
} from 'react-native';
import {
  Card,
  Title,
  Paragraph,
  Button,
  TextInput,
  Badge,
  Chip,
  FAB,
  List,
  Divider,
} from 'react-native-paper';
import { Ionicons } from '@expo/vector-icons';
import { SupportTicket } from '../../types/navigation';

// Mock support tickets data
const mockTickets: SupportTicket[] = [
  {
    id: 'TKT-001',
    title: 'Order Delivery Delay',
    description: 'My order was supposed to be delivered yesterday but it hasn\'t arrived yet. Please provide an update on the delivery status.',
    status: 'In Progress',
    priority: 'High',
    customer: {
      id: '1',
      name: 'Rajesh Kumar',
      email: 'rajesh.kumar@abctextiles.com',
      role: 'CUSTOMER'
    },
    assignedTo: 'Support Agent 1',
    createdAt: '2024-10-12T09:30:00Z',
    updatedAt: '2024-10-13T14:20:00Z',
    messages: [
      {
        id: '1',
        content: 'My order was supposed to be delivered yesterday but it hasn\'t arrived yet. Please provide an update on the delivery status.',
        sender: {
          id: '1',
          name: 'Rajesh Kumar',
          email: 'rajesh.kumar@abctextiles.com',
          role: 'CUSTOMER'
        },
        timestamp: '2024-10-12T09:30:00Z'
      },
      {
        id: '2',
        content: 'Thank you for contacting us. I\'ve checked your order status and it seems there was a delay due to weather conditions. Your order is now out for delivery and should reach you by end of day today.',
        sender: {
          id: 'support1',
          name: 'Support Agent 1',
          email: 'support1@leo7g.com',
          role: 'SUPPORT'
        },
        timestamp: '2024-10-13T10:15:00Z'
      }
    ]
  },
  {
    id: 'TKT-002',
    title: 'Product Quality Issue',
    description: 'The Brother XM2701 sewing machine I received has some threading issues. The automatic needle threader is not working properly.',
    status: 'Open',
    priority: 'Medium',
    customer: {
      id: '1',
      name: 'Rajesh Kumar',
      email: 'rajesh.kumar@abctextiles.com',
      role: 'CUSTOMER'
    },
    createdAt: '2024-10-13T11:45:00Z',
    updatedAt: '2024-10-13T11:45:00Z',
    messages: [
      {
        id: '1',
        content: 'The Brother XM2701 sewing machine I received has some threading issues. The automatic needle threader is not working properly.',
        sender: {
          id: '1',
          name: 'Rajesh Kumar',
          email: 'rajesh.kumar@abctextiles.com',
          role: 'CUSTOMER'
        },
        timestamp: '2024-10-13T11:45:00Z'
      }
    ]
  },
  {
    id: 'TKT-003',
    title: 'Bulk Order Discount',
    description: 'I want to place an order for 50 sewing machines for my textile business. Please provide bulk pricing and delivery timeline.',
    status: 'Resolved',
    priority: 'Low',
    customer: {
      id: '1',
      name: 'Rajesh Kumar',
      email: 'rajesh.kumar@abctextiles.com',
      role: 'CUSTOMER'
    },
    assignedTo: 'Sales Team',
    createdAt: '2024-10-10T14:20:00Z',
    updatedAt: '2024-10-11T16:30:00Z',
    messages: [
      {
        id: '1',
        content: 'I want to place an order for 50 sewing machines for my textile business. Please provide bulk pricing and delivery timeline.',
        sender: {
          id: '1',
          name: 'Rajesh Kumar',
          email: 'rajesh.kumar@abctextiles.com',
          role: 'CUSTOMER'
        },
        timestamp: '2024-10-10T14:20:00Z'
      },
      {
        id: '2',
        content: 'Thank you for your interest in bulk purchase. Our sales team will contact you within 24 hours with a customized quote and delivery timeline.',
        sender: {
          id: 'sales1',
          name: 'Sales Representative',
          email: 'sales@leo7g.com',
          role: 'EMPLOYEE'
        },
        timestamp: '2024-10-11T16:30:00Z'
      }
    ]
  }
];

const statusColors = {
  'Open': '#f59e0b',
  'In Progress': '#3b82f6',
  'Resolved': '#10b981',
  'Closed': '#6b7280'
} as const;

const priorityColors = {
  'Low': '#10b981',
  'Medium': '#f59e0b',
  'High': '#ef4444',
  'Critical': '#dc2626'
} as const;

const SupportScreen: React.FC = () => {
  const [tickets, setTickets] = useState<SupportTicket[]>(mockTickets);
  const [selectedStatus, setSelectedStatus] = useState<string>('All');
  const [refreshing, setRefreshing] = useState(false);
  const [showNewTicketForm, setShowNewTicketForm] = useState(false);
  const [newTicket, setNewTicket] = useState({
    title: '',
    description: '',
    priority: 'Medium' as SupportTicket['priority']
  });

  const statusFilters = ['All', 'Open', 'In Progress', 'Resolved', 'Closed'];
  const priorityOptions: SupportTicket['priority'][] = ['Low', 'Medium', 'High', 'Critical'];

  const filteredTickets = selectedStatus === 'All' 
    ? tickets 
    : tickets.filter(ticket => ticket.status === selectedStatus);

  const onRefresh = React.useCallback(() => {
    setRefreshing(true);
    setTimeout(() => {
      setRefreshing(false);
    }, 2000);
  }, []);

  const handleCreateTicket = () => {
    if (!newTicket.title.trim() || !newTicket.description.trim()) {
      Alert.alert('Error', 'Please fill in all required fields');
      return;
    }

    const ticket: SupportTicket = {
      id: `TKT-${String(tickets.length + 1).padStart(3, '0')}`,
      title: newTicket.title,
      description: newTicket.description,
      status: 'Open',
      priority: newTicket.priority,
      customer: {
        id: '1',
        name: 'Rajesh Kumar',
        email: 'rajesh.kumar@abctextiles.com',
        role: 'CUSTOMER'
      },
      createdAt: new Date().toISOString(),
      updatedAt: new Date().toISOString(),
      messages: [
        {
          id: '1',
          content: newTicket.description,
          sender: {
            id: '1',
            name: 'Rajesh Kumar',
            email: 'rajesh.kumar@abctextiles.com',
            role: 'CUSTOMER'
          },
          timestamp: new Date().toISOString()
        }
      ]
    };

    setTickets([ticket, ...tickets]);
    setNewTicket({ title: '', description: '', priority: 'Medium' });
    setShowNewTicketForm(false);
    Alert.alert('Success', 'Support ticket created successfully');
  };

  const getStatusIcon = (status: SupportTicket['status']) => {
    switch (status) {
      case 'Open':
        return 'mail-open-outline';
      case 'In Progress':
        return 'cog-outline';
      case 'Resolved':
        return 'checkmark-circle-outline';
      case 'Closed':
        return 'archive-outline';
      default:
        return 'help-circle-outline';
    }
  };

  const getPriorityIcon = (priority: SupportTicket['priority']) => {
    switch (priority) {
      case 'Low':
        return 'chevron-down';
      case 'Medium':
        return 'remove';
      case 'High':
        return 'chevron-up';
      case 'Critical':
        return 'warning';
      default:
        return 'help-circle-outline';
    }
  };

  const formatDate = (dateString: string) => {
    return new Date(dateString).toLocaleDateString('en-IN', {
      year: 'numeric',
      month: 'short',
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit',
    });
  };

  const formatRelativeTime = (dateString: string) => {
    const now = new Date();
    const date = new Date(dateString);
    const diffInHours = Math.floor((now.getTime() - date.getTime()) / (1000 * 60 * 60));
    
    if (diffInHours < 1) {
      return 'Just now';
    } else if (diffInHours < 24) {
      return `${diffInHours}h ago`;
    } else {
      const diffInDays = Math.floor(diffInHours / 24);
      return `${diffInDays}d ago`;
    }
  };

  if (showNewTicketForm) {
    return (
      <View style={styles.container}>
        <ScrollView style={styles.content}>
          <Card style={styles.formCard}>
            <Card.Content>
              <Title style={styles.formTitle}>Create New Support Ticket</Title>
              
              <TextInput
                label="Title *"
                value={newTicket.title}
                onChangeText={(text) => setNewTicket({ ...newTicket, title: text })}
                style={styles.input}
                mode="outlined"
              />
              
              <TextInput
                label="Description *"
                value={newTicket.description}
                onChangeText={(text) => setNewTicket({ ...newTicket, description: text })}
                multiline
                numberOfLines={4}
                style={styles.input}
                mode="outlined"
              />
              
              <Text style={styles.priorityLabel}>Priority</Text>
              <View style={styles.priorityContainer}>
                {priorityOptions.map((priority) => (
                  <Chip
                    key={priority}
                    mode={newTicket.priority === priority ? 'flat' : 'outlined'}
                    selected={newTicket.priority === priority}
                    onPress={() => setNewTicket({ ...newTicket, priority })}
                    style={styles.priorityChip}
                    textStyle={{ 
                      color: newTicket.priority === priority 
                        ? 'white' 
                        : priorityColors[priority] 
                    }}
                    selectedColor={priorityColors[priority]}
                  >
                    {priority}
                  </Chip>
                ))}
              </View>
              
              <View style={styles.formActions}>
                <Button
                  mode="outlined"
                  onPress={() => setShowNewTicketForm(false)}
                  style={styles.actionButton}
                >
                  Cancel
                </Button>
                <Button
                  mode="contained"
                  onPress={handleCreateTicket}
                  style={styles.actionButton}
                >
                  Create Ticket
                </Button>
              </View>
            </Card.Content>
          </Card>
        </ScrollView>
      </View>
    );
  }

  return (
    <View style={styles.container}>
      {/* Status Filter */}
      <ScrollView
        horizontal
        showsHorizontalScrollIndicator={false}
        style={styles.filterContainer}
      >
        {statusFilters.map((status) => (
          <Chip
            key={status}
            mode={selectedStatus === status ? 'flat' : 'outlined'}
            selected={selectedStatus === status}
            onPress={() => setSelectedStatus(status)}
            style={styles.filterChip}
          >
            {status}
          </Chip>
        ))}
      </ScrollView>

      {/* Support Options */}
      <Card style={styles.supportCard}>
        <Card.Content>
          <Title style={styles.supportTitle}>Get Help</Title>
          <View style={styles.supportOptions}>
            <List.Item
              title="Live Chat"
              description="Chat with our support team"
              left={props => <List.Icon {...props} icon="chat" />}
              right={props => <List.Icon {...props} icon="chevron-right" />}
              onPress={() => Alert.alert('Live Chat', 'This feature will be implemented')}
            />
            <Divider />
            <List.Item
              title="Call Support"
              description="+91 1800-123-4567 (Toll Free)"
              left={props => <List.Icon {...props} icon="phone" />}
              right={props => <List.Icon {...props} icon="chevron-right" />}
              onPress={() => Alert.alert('Call Support', 'Calling support...')}
            />
            <Divider />
            <List.Item
              title="Video Call"
              description="Schedule a video consultation"
              left={props => <List.Icon {...props} icon="video" />}
              right={props => <List.Icon {...props} icon="chevron-right" />}
              onPress={() => Alert.alert('Video Call', 'This feature will be implemented')}
            />
          </View>
        </Card.Content>
      </Card>

      {/* Tickets List */}
      <ScrollView
        style={styles.ticketsContainer}
        refreshControl={
          <RefreshControl refreshing={refreshing} onRefresh={onRefresh} />
        }
      >
        <Text style={styles.resultsText}>
          {filteredTickets.length} ticket{filteredTickets.length !== 1 ? 's' : ''} found
        </Text>

        {filteredTickets.map((ticket) => (
          <Card key={ticket.id} style={styles.ticketCard}>
            <Card.Content>
              {/* Ticket Header */}
              <View style={styles.ticketHeader}>
                <View style={styles.ticketInfo}>
                  <Text style={styles.ticketId}>{ticket.id}</Text>
                  <Text style={styles.ticketTitle} numberOfLines={2}>
                    {ticket.title}
                  </Text>
                </View>
                <View style={styles.ticketBadges}>
                  <Badge 
                    style={[
                      styles.statusBadge, 
                      { backgroundColor: statusColors[ticket.status] }
                    ]}
                  >
                    {ticket.status}
                  </Badge>
                  <Badge 
                    style={[
                      styles.priorityBadge,
                      { backgroundColor: priorityColors[ticket.priority] }
                    ]}
                  >
                    {ticket.priority}
                  </Badge>
                </View>
              </View>

              {/* Ticket Description */}
              <Paragraph style={styles.ticketDescription} numberOfLines={3}>
                {ticket.description}
              </Paragraph>

              {/* Ticket Details */}
              <View style={styles.ticketDetails}>
                <View style={styles.detailItem}>
                  <Ionicons 
                    name={getStatusIcon(ticket.status)} 
                    size={16} 
                    color={statusColors[ticket.status]} 
                  />
                  <Text style={styles.detailText}>
                    Created {formatRelativeTime(ticket.createdAt)}
                  </Text>
                </View>
                <View style={styles.detailItem}>
                  <Ionicons 
                    name="time-outline" 
                    size={16} 
                    color="#64748b" 
                  />
                  <Text style={styles.detailText}>
                    Updated {formatRelativeTime(ticket.updatedAt)}
                  </Text>
                </View>
                {ticket.assignedTo && (
                  <View style={styles.detailItem}>
                    <Ionicons 
                      name="person-outline" 
                      size={16} 
                      color="#64748b" 
                    />
                    <Text style={styles.detailText}>
                      Assigned to {ticket.assignedTo}
                    </Text>
                  </View>
                )}
                <View style={styles.detailItem}>
                  <Ionicons 
                    name="chatbubbles-outline" 
                    size={16} 
                    color="#64748b" 
                  />
                  <Text style={styles.detailText}>
                    {ticket.messages.length} message{ticket.messages.length !== 1 ? 's' : ''}
                  </Text>
                </View>
              </View>

              {/* Action Buttons */}
              <View style={styles.ticketActions}>
                <Button
                  mode="outlined"
                  onPress={() => Alert.alert('View Details', `Viewing ticket ${ticket.id}`)}
                  style={styles.actionButton}
                  icon="eye"
                  compact
                >
                  View Details
                </Button>
                <Button
                  mode="contained"
                  onPress={() => Alert.alert('Reply', `Replying to ticket ${ticket.id}`)}
                  style={styles.actionButton}
                  icon="reply"
                  compact
                >
                  Reply
                </Button>
              </View>
            </Card.Content>
          </Card>
        ))}

        <View style={styles.bottomPadding} />
      </ScrollView>

      {/* FAB for creating new ticket */}
      <FAB
        icon="plus"
        label="New Ticket"
        onPress={() => setShowNewTicketForm(true)}
        style={styles.fab}
      />
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#f8fafc',
  },
  filterContainer: {
    paddingHorizontal: 16,
    paddingVertical: 12,
  },
  filterChip: {
    marginRight: 8,
  },
  supportCard: {
    marginHorizontal: 16,
    marginBottom: 16,
    elevation: 2,
  },
  supportTitle: {
    fontSize: 18,
    fontWeight: 'bold',
    color: '#1e293b',
    marginBottom: 8,
  },
  supportOptions: {
    marginTop: 8,
  },
  ticketsContainer: {
    flex: 1,
    paddingHorizontal: 16,
  },
  resultsText: {
    fontSize: 14,
    color: '#64748b',
    marginBottom: 12,
  },
  ticketCard: {
    marginBottom: 16,
    elevation: 2,
  },
  ticketHeader: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'flex-start',
    marginBottom: 8,
  },
  ticketInfo: {
    flex: 1,
    marginRight: 12,
  },
  ticketId: {
    fontSize: 12,
    color: '#64748b',
    fontWeight: '500',
    marginBottom: 4,
  },
  ticketTitle: {
    fontSize: 16,
    fontWeight: '600',
    color: '#1e293b',
  },
  ticketBadges: {
    alignItems: 'flex-end',
    gap: 4,
  },
  statusBadge: {
    color: 'white',
  },
  priorityBadge: {
    color: 'white',
  },
  ticketDescription: {
    fontSize: 14,
    color: '#64748b',
    marginBottom: 12,
    lineHeight: 20,
  },
  ticketDetails: {
    marginBottom: 12,
    gap: 4,
  },
  detailItem: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 6,
  },
  detailText: {
    fontSize: 12,
    color: '#64748b',
  },
  ticketActions: {
    flexDirection: 'row',
    gap: 8,
  },
  actionButton: {
    flex: 1,
  },
  fab: {
    position: 'absolute',
    margin: 16,
    right: 0,
    bottom: 0,
  },
  content: {
    flex: 1,
    padding: 16,
  },
  formCard: {
    elevation: 2,
  },
  formTitle: {
    fontSize: 20,
    fontWeight: 'bold',
    color: '#1e293b',
    marginBottom: 16,
  },
  input: {
    marginBottom: 16,
    backgroundColor: 'white',
  },
  priorityLabel: {
    fontSize: 16,
    fontWeight: '500',
    color: '#1e293b',
    marginBottom: 8,
  },
  priorityContainer: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    gap: 8,
    marginBottom: 24,
  },
  priorityChip: {
    marginRight: 0,
  },
  formActions: {
    flexDirection: 'row',
    gap: 12,
  },
  bottomPadding: {
    height: 20,
  },
});

export default SupportScreen;