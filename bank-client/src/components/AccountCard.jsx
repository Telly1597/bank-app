export default function AccountCard({ account, onTransaction }) {
  return (
    <div className="account-card">
      <h2>{account.type} Account</h2>
      <p className="balance">${account.balance.toLocaleString()}</p>

      <div className="actions">
        <button onClick={onTransaction}>Deposit</button>
        <button onClick={onTransaction}>Withdraw</button>
      </div>
    </div>
  );
}
